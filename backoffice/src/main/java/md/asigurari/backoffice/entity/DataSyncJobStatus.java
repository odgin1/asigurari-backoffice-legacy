package md.asigurari.backoffice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "data_sync_job_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataSyncJobStatus {

  @Id
  @Column(name = "job_name", nullable = false, length = 100)
  private String jobName;

  @Column(name = "last_success_for_date")
  private LocalDate lastSuccessForDate;

  @Column(name = "last_success_at")
  private LocalDateTime lastSuccessAt;

  @Column(name = "last_attempt_at")
  private LocalDateTime lastAttemptAt;

  @Column(name = "last_failure_at")
  private LocalDateTime lastFailureAt;

  @Column(name = "last_error_message", length = 1000)
  private String lastErrorMessage;

  @Version
  private long version;
}
