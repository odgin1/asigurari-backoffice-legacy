package md.asigurari.backoffice.service;

import com.odgi.broker.services.model.BaseInsuranceModel;
import com.odgi.broker.services.model.CanceledModel;
import com.odgi.broker.services.model.EmployeeModel;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.InsuredVehicleModel;
import com.odgi.broker.services.model.JuridicalPersonModel;
import com.odgi.broker.services.model.PhysicalPersonModel;
import com.odgi.broker.services.model.RcaInsuranceModel;
import md.asigurari.backoffice.entity.BaseInsurance;
import md.asigurari.backoffice.entity.Canceled;
import md.asigurari.backoffice.entity.GreenCardInsurance;
import md.asigurari.backoffice.entity.InsuredVehicle;
import md.asigurari.backoffice.entity.InvolvedParty;
import md.asigurari.backoffice.entity.RcaInsurance;
import md.asigurari.backoffice.entity.User;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class RcaAdapterMapper {

  public RcaInsurance mapRcaInsurance(RcaInsuranceModel model, RcaInsurance existing, User existingUserFromDb,
    InsuredVehicle existingFromDb, InvolvedParty existingFromDB) {
    RcaInsurance target;
    LocalDateTime now = LocalDateTime.now();
    if (existing != null) {
      target = existing;
      target.setModifiedAt(now);
    } else {
      target = new RcaInsurance();
      target.setCreatedAt(now);
      target.setModifiedAt(now);
    }
    mapBaseInsurance(model.getBaseInsuranceModel(), target, existingUserFromDb, existingFromDb, existingFromDB);
    return target;
  }

  public GreenCardInsurance mapGreenCardInsurance(GreenCardInsuranceModel model, GreenCardInsurance existing, User existingUserFromDb,
    InsuredVehicle existingFromDb, InvolvedParty existingFromDB) {
    GreenCardInsurance target;
    LocalDateTime now = LocalDateTime.now();
    if (existing != null) {
      target = existing;
      target.setModifiedAt(now);
    } else {
      target = new GreenCardInsurance();
      target.setCreatedAt(now);
      target.setModifiedAt(now);
    }
    mapBaseInsurance(model.getBaseInsuranceModel(), target, existingUserFromDb, existingFromDb, existingFromDB);
    return target;
  }

  private void mapBaseInsurance(BaseInsuranceModel model, BaseInsurance entity, User existingUserFromDb, InsuredVehicle existingFromDb,
    InvolvedParty existingFromDB) {
    entity.setDocumentId(model.getDocumentId());
    entity.setContractNr(model.getContractNr());
    entity.setFiscalDocumentNumber(model.getFiscalDocumentNumber());
    entity.setStartDate(model.getStartDate());
    entity.setExpireDate(model.getExpireDate());
    entity.setPaymentDate(model.getPaymentDate());
    entity.setValidationDate(model.getValidationDate());
    entity.setCanceled(mapCanceled(model.getCanceledModel()));
    entity.setInvolvedParty(mapInvolvedParty(model.getPhysicalPersonModel(), model.getJuridicalPersonModel(), existingFromDB));
    entity.setInsuredVehicle(mapVehicle(model.getInsuredVehicleModel(), existingFromDb));

    if (existingUserFromDb == null) {
      EmployeeModel employeeModel = model.getEmployeeModel();
      User user = new User();
      user.setRcaDataCode(String.valueOf(employeeModel.id()));
      if (employeeModel.idnp() != null) {
        user.setIdnp(employeeModel.idnp().value());
        user.setUsername(employeeModel.idnp().value());
      }
      user.setFirstName(employeeModel.firstName());
      user.setLastName(employeeModel.lastName());
      user.setFullName(employeeModel.fullName());
      LocalDateTime now = LocalDateTime.now();
      user.setCreatedAt(now);
      user.setModifiedAt(now);
      entity.setUser(user);
    } else {
      if (!existingUserFromDb.getRcaDataCode().equals(String.valueOf(model.getEmployeeModel().id()))) {
        entity.getUser().setRcaDataCode(String.valueOf(model.getEmployeeModel().id()));
        entity.getUser().setModifiedAt(LocalDateTime.now());
      }
    }

    entity.setDemandDate(model.getDemandDate());
    entity.setPremiumDate(model.getPremiumDate());
    entity.setPrimeSum(model.getPrimeSum());
    entity.setTotalPrimeSum(model.getTotalPrimeSum());
    entity.setTrailerPrimeSum(model.getTrailerPrimeSum());
    entity.setBonusMalusClass(model.getBonusMalusClass());
  }

  private Canceled mapCanceled(CanceledModel model) {
    if (model == null) {
      return null;
    }
    Canceled canceled = new Canceled();
    canceled.setCanceledDate(model.canceledDate());
    canceled.setCanceledSum(model.canceledSum());
    canceled.setCanceledCoefficient(model.canceledCoefficient());
    canceled.setCanceledSumLei(model.canceledSumLei());
    return canceled;
  }

  private InvolvedParty mapInvolvedParty(
    PhysicalPersonModel physicalPersonModel,
    JuridicalPersonModel juridicalPersonModel,
    InvolvedParty existingFromDB
  ) {
    if (physicalPersonModel == null && juridicalPersonModel == null) {
      return null;
    }
    InvolvedParty party;
    LocalDateTime now = LocalDateTime.now();
    if (existingFromDB != null) {
      party = existingFromDB;
      party.setModifiedAt(now);
    } else {
      party = new InvolvedParty();
      party.setCreatedAt(now);
      party.setModifiedAt(now);
    }
    if (physicalPersonModel != null) {
      party.setFirstName(physicalPersonModel.firstName());
      party.setLastName(physicalPersonModel.lastName());
      party.setFullName(physicalPersonModel.fullName());
      party.setIdnx(physicalPersonModel.idnx() != null ? physicalPersonModel.idnx().value() : null);
      party.setBirthDate(physicalPersonModel.birthDate());
      party.setCompanyName(null);
      party.setAddress(null);
      party.setFirstDrivingLicenseRelease(physicalPersonModel.firstDrivingLicenseRelease());
    } else {
      party.setCompanyName(juridicalPersonModel.companyName());
      party.setFullName(juridicalPersonModel.companyName());
      party.setAddress(juridicalPersonModel.address());
      party.setIdnx(juridicalPersonModel.idnx() != null ? juridicalPersonModel.idnx().value() : null);
      party.setFirstName(null);
      party.setLastName(juridicalPersonModel.companyName());
      party.setFirstDrivingLicenseRelease(juridicalPersonModel.firstDrivingLicenseRelease());
    }
    return party;
  }

  private InsuredVehicle mapVehicle(InsuredVehicleModel model, InsuredVehicle existingFromDB) {
    if (model == null) {
      return null;
    }
    InsuredVehicle vehicle;
    LocalDateTime now = LocalDateTime.now();
    if (existingFromDB != null) {
      vehicle = existingFromDB;
      vehicle.setModifiedAt(now);
    } else {
      vehicle = new InsuredVehicle();
      vehicle.setCreatedAt(now);
      vehicle.setModifiedAt(now);
    }
    vehicle.setRegistrationCertificateNr(model.registrationCertificateNr());
    vehicle.setPlateNr(model.plateNr());
    vehicle.setBrand(model.brand());
    vehicle.setModel(model.model());
    vehicle.setManufactureYear(model.manufactureYear());
    vehicle.setVinCode(model.vinCode());
    vehicle.setIdnv(model.idnx() != null ? model.idnx().value() : null);
    vehicle.setEngineNr(model.engineNr());
    vehicle.setTrailerRegistrationCertificateNr(model.trailerRegistrationCertificateNr());
    vehicle.setTrailerPlateNr(model.trailerPlateNr());
    vehicle.setTrailerBrand(model.trailerBrand());
    vehicle.setTrailerModel(model.trailerModel());
    vehicle.setTrailerVinCode(model.trailerVinCode());
    return vehicle;
  }
}
