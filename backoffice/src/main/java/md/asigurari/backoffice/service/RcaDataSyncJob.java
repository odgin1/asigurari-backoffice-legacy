package md.asigurari.backoffice.service;

import com.odgi.broker.services.GreenCardDataService;
import com.odgi.broker.services.RcaDataService;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.RcaInsuranceModel;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import md.asigurari.backoffice.entity.DataSyncJobStatus;
import md.asigurari.backoffice.repository.DataSyncJobStatusRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Component
@RequiredArgsConstructor
@Slf4j
public class RcaDataSyncJob {

  static final String JOB_NAME = "RCA_GREEN_CARD_IMPORT";

  private final RcaDataService rcaDataService;
  private final GreenCardDataService greenCardDataService;
  private final RcaDocumentPersistenceService persistenceService;
  private final DataSyncJobStatusRepository jobStatusRepository;

  private final AtomicBoolean running = new AtomicBoolean(false);

  @Value("${rca.sync.zone:Europe/Chisinau}")
  private ZoneId zoneId;

  @Scheduled(cron = "0 0 0 * * *", zone = "${rca.sync.zone:Europe/Chisinau}")
  public void runNightlySync() {
    triggerSync("midnight");
  }

  @Scheduled(fixedDelayString = "PT1H")
  public void retryFailedSync() {
    LocalDate targetDay = LocalDate.now(zoneId).minusDays(1);
    DataSyncJobStatus status = jobStatusRepository.findByJobName(JOB_NAME).orElse(null);
    if (status != null && status.getLastSuccessForDate() != null && !status.getLastSuccessForDate().isBefore(targetDay)) {
      log.debug("Hourly retry skipped: job already up to date for {}", status.getLastSuccessForDate());
      return;
    }
    triggerSync("hourly-retry");
  }

  private void triggerSync(String trigger) {
    if (!running.compareAndSet(false, true)) {
      log.warn("RCA/GreenCard sync already running, skipped trigger {}", trigger);
      return;
    }
    try {
      performSync(trigger);
    } finally {
      running.set(false);
    }
  }

  @Transactional(noRollbackFor = Exception.class)
  protected void performSync(String trigger) {
    LocalDate targetDay = LocalDate.now(zoneId).minusDays(1);
    DataSyncJobStatus status = jobStatusRepository.findByJobName(JOB_NAME)
      .orElse(DataSyncJobStatus.builder().jobName(JOB_NAME).build());

    LocalDate startDay = status.getLastSuccessForDate() != null
      ? status.getLastSuccessForDate().plusDays(1)
      : targetDay;

    if (startDay.isAfter(targetDay)) {
      log.info("No sync needed for trigger {} because last successful day {} is after target {}", trigger, status.getLastSuccessForDate(), targetDay);
      return;
    }

    ZonedDateTime startDateTime = startDay.atStartOfDay(zoneId);
    ZonedDateTime endDateTime = targetDay.plusDays(1).atStartOfDay(zoneId).minusNanos(1);

    updateStatus(statusUpdate -> statusUpdate.setLastAttemptAt(ZonedDateTime.now(zoneId).toLocalDateTime()));

    try {
      log.info("Starting RCA sync (trigger: {}) for {} to {}", trigger, startDateTime, endDateTime);
      List<RcaInsuranceModel> rcaDocuments = rcaDataService.fetchRcaDocuments(startDateTime, endDateTime);

      persistenceService.saveRcaDocuments(rcaDocuments);

      updateStatus(statusUpdate -> {
        statusUpdate.setLastSuccessForDate(targetDay);
        statusUpdate.setLastSuccessAt(ZonedDateTime.now(zoneId).toLocalDateTime());
        statusUpdate.setLastFailureAt(null);
        statusUpdate.setLastErrorMessage(null);
      });

      log.info("RCA sync finished (trigger: {}) with {} RCA docs ", trigger, rcaDocuments.size());
    } catch (Exception ex) {
      updateStatus(statusUpdate -> {
        statusUpdate.setLastFailureAt(ZonedDateTime.now(zoneId).toLocalDateTime());
        statusUpdate.setLastErrorMessage(trimError(ex.getMessage()));
      });
      log.error("RCA sync failed on trigger {}: {}", trigger, ex.getMessage(), ex);
      throw ex;
    }

    try {
      log.info("Starting GreenCard sync (trigger: {}) for {} to {}", trigger, startDateTime, endDateTime);
      List<GreenCardInsuranceModel> greenCardDocuments = greenCardDataService.fetchGreenCardDocuments(startDateTime, endDateTime);

      persistenceService.saveGreenCardDocuments(greenCardDocuments);

      updateStatus(statusUpdate -> {
        statusUpdate.setLastSuccessForDate(targetDay);
        statusUpdate.setLastSuccessAt(ZonedDateTime.now(zoneId).toLocalDateTime());
        statusUpdate.setLastFailureAt(null);
        statusUpdate.setLastErrorMessage(null);
      });

      log.info("GreenCard sync finished (trigger: {}) with {} GreenCard docs", trigger, greenCardDocuments.size());
    } catch (Exception ex) {
      updateStatus(statusUpdate -> {
        statusUpdate.setLastFailureAt(ZonedDateTime.now(zoneId).toLocalDateTime());
        statusUpdate.setLastErrorMessage(trimError(ex.getMessage()));
      });
      log.error("GreenCard sync failed on trigger {}: {}", trigger, ex.getMessage(), ex);
      throw ex;
    }
  }

  private void updateStatus(Consumer<DataSyncJobStatus> updater) {
    int attempts = 0;
    while (attempts < 3) {
      try {
        DataSyncJobStatus current = jobStatusRepository.findByJobName(JOB_NAME)
          .orElse(DataSyncJobStatus.builder().jobName(JOB_NAME).build());
        updater.accept(current);
        jobStatusRepository.saveAndFlush(current);
        return;
      } catch (ObjectOptimisticLockingFailureException lockingEx) {
        attempts++;
        log.warn("Job status update conflict (attempt {}): {}", attempts, lockingEx.getMessage());
        try {
          Thread.sleep(50L * attempts);
        } catch (InterruptedException ie) {
          Thread.currentThread().interrupt();
          break;
        }
      }
    }
    log.error("Job status update failed after retries; status may be stale.");
  }

  private String trimError(String message) {
    if (!StringUtils.hasText(message)) {
      return null;
    }
    String trimmed = message.trim();
    return trimmed.length() > 950 ? trimmed.substring(0, 950) : trimmed;
  }
}
