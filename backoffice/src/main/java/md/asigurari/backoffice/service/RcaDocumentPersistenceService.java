package md.asigurari.backoffice.service;

import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.RcaInsuranceModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import md.asigurari.backoffice.entity.GreenCardInsurance;
import md.asigurari.backoffice.entity.InsuredVehicle;
import md.asigurari.backoffice.entity.InvolvedParty;
import md.asigurari.backoffice.entity.RcaInsurance;
import md.asigurari.backoffice.repository.GreenCardInsuranceRepository;
import md.asigurari.backoffice.repository.InsuredVehicleRepository;
import md.asigurari.backoffice.repository.InvolvedPartyRepository;
import md.asigurari.backoffice.repository.RcaInsuranceRepository;
import md.asigurari.backoffice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RcaDocumentPersistenceService {

  private final RcaInsuranceRepository rcaInsuranceRepository;
  private final GreenCardInsuranceRepository greenCardInsuranceRepository;
  private final RcaAdapterMapper mapper;
  private final UserRepository userRepository;
  private final InsuredVehicleRepository insuredVehicleRepository;
  private final InvolvedPartyRepository involvedPartyRepository;

  @Transactional
  public void saveRcaDocuments(List<RcaInsuranceModel> models) {
    models.forEach(this::saveRcaDocument);
  }

  @Transactional
  public void saveGreenCardDocuments(List<GreenCardInsuranceModel> models) {
    models.forEach(this::saveGreenCardDocument);
  }

  private void saveRcaDocument(RcaInsuranceModel model) {
    long documentId = model.getBaseInsuranceModel().getDocumentId();
    RcaInsurance existing = rcaInsuranceRepository.findByDocumentId(documentId).orElse(null);
    String idnp = model.getBaseInsuranceModel().getEmployeeModel().idnp().value();
    userRepository.findByIdnp(idnp).ifPresentOrElse(user -> {
      String newCode = String.valueOf(model.getBaseInsuranceModel().getEmployeeModel().id());
      if (user.getRcaDataCode() == null || !user.getRcaDataCode().equals(newCode)) {
        user.setRcaDataCode(newCode);
        user.setModifiedAt(LocalDateTime.now());
        userRepository.save(user);
      }
    }, () -> log.error("Saving RCA document {} without linked user; no user found for idnp {}", documentId, idnp));
    InvolvedParty existingInvolvedParty = involvedPartyRepository.findByIdnx(model.getBaseInsuranceModel().getPersonIdnx()).orElse(null);
    InsuredVehicle existingInsuredVehicle = insuredVehicleRepository.findByVinCode(model.getBaseInsuranceModel().getInsuredVehicleModel().vinCode()).orElse(null);
    RcaInsurance toPersist = mapper.mapRcaInsurance(model, existing, existingInsuredVehicle, existingInvolvedParty);
    rcaInsuranceRepository.save(toPersist);
    log.debug("Persisted RCA document {}, update={}", documentId, existing != null);
  }

  private void saveGreenCardDocument(GreenCardInsuranceModel model) {
    long documentId = model.getBaseInsuranceModel().getDocumentId();
    GreenCardInsurance existing = greenCardInsuranceRepository.findByDocumentId(documentId).orElse(null);
    String idnp = model.getBaseInsuranceModel().getEmployeeModel().idnp().value();
    userRepository.findByIdnp(idnp).ifPresentOrElse(user -> {
      String newCode = String.valueOf(model.getBaseInsuranceModel().getEmployeeModel().id());
      if (user.getRcaDataCode() == null || !user.getRcaDataCode().equals(newCode)) {
        user.setRcaDataCode(newCode);
        user.setModifiedAt(LocalDateTime.now());
        userRepository.save(user);
      }
    }, () -> log.error("Saving GreenCard document {} without linked user; no user found for idnp {}", documentId, idnp));
    InvolvedParty existingInvolvedParty = involvedPartyRepository.findByIdnx(model.getBaseInsuranceModel().getPersonIdnx()).orElse(null);
    InsuredVehicle existingInsuredVehicle = insuredVehicleRepository.findByVinCode(model.getBaseInsuranceModel().getInsuredVehicleModel().vinCode()).orElse(null);
    GreenCardInsurance toPersist = mapper.mapGreenCardInsurance(model, existing, existingInsuredVehicle, existingInvolvedParty);
    greenCardInsuranceRepository.save(toPersist);
    log.debug("Persisted Green Card document {}, update={}", documentId, existing != null);
  }
}
