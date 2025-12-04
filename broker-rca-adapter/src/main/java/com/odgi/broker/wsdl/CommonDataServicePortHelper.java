package com.odgi.broker.wsdl;

import com.odgi.broker.services.model.BaseInsuranceModel;
import com.odgi.broker.services.model.EmployeeModel;
import com.odgi.broker.services.model.IDNX;
import com.odgi.broker.services.model.InsuredVehicleModel;
import md.rcaapi.generated.BaseDocumentModel;
import md.rcaapi.generated.Company;
import md.rcaapi.generated.CompanyModel;
import md.rcaapi.generated.Employee;
import md.rcaapi.generated.EmployeeInput;
import md.rcaapi.generated.JuridicalPersonModel;
import md.rcaapi.generated.Person;
import md.rcaapi.generated.PhysicalPersonModel;
import md.rcaapi.generated.Vehicle;
import md.rcaapi.generated.VehicleModel;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.Year;
import java.util.StringJoiner;

public class CommonDataServicePortHelper {

  public static BaseDocumentModel fromBaseInsuranceModel(BaseInsuranceModel baseInsuranceModel,
    BaseDocumentModel toBeFilled) {
    toBeFilled.setEmployee(createEmployeeInput(baseInsuranceModel));
    toBeFilled.setBroker(createBrokerModel(baseInsuranceModel));
    toBeFilled.setCompany(createCompanyModel(baseInsuranceModel));
    toBeFilled.setInsuredPhysicalPerson(createPhysicalPersonModel(baseInsuranceModel));
    toBeFilled.setInsuredJuridicalPerson(createJuridicalPersonModel(baseInsuranceModel));
    toBeFilled.setInsuredTrailer(null); //TODO add optional InsuredTrailer
    toBeFilled.setInsuredVehicle(createVehicleModel(baseInsuranceModel));
    XMLGregorianCalendar startDate = DateUtils.toXMLGregorianCalendar(baseInsuranceModel.getStartDate());
    toBeFilled.setStartDate(startDate);
    XMLGregorianCalendar paymentDate = DateUtils.toXMLGregorianCalendar(baseInsuranceModel.getPaymentDate());
    toBeFilled.setPaymentDate(paymentDate);
    return toBeFilled;
  }
  public static EmployeeInput createEmployeeInput(BaseInsuranceModel insuranceModel) {
    EmployeeInput employeeInput = new EmployeeInput();
    employeeInput.setIDNP(insuranceModel.getEmployeeModel().idnp().value());
    return employeeInput;
  }

  public static CompanyModel createCompanyModel(BaseInsuranceModel insuranceModel) {
    com.odgi.broker.services.model.CompanyModel companyModel = insuranceModel.getCompanyModel();
    if (companyModel == null) {
      return null;
    }
    CompanyModel model = new CompanyModel();
    model.setIDNO(companyModel.idno().value());
    return model;
  }

  public static CompanyModel createBrokerModel(BaseInsuranceModel insuranceModel) {
    com.odgi.broker.services.model.CompanyModel companyModel = insuranceModel.getBrokerModel();
    if (companyModel == null) {
      return null;
    }
    CompanyModel model = new CompanyModel();
    model.setIDNO(companyModel.idno().value());
    return model;
  }

  public static PhysicalPersonModel createPhysicalPersonModel(BaseInsuranceModel insuranceModel) {
    com.odgi.broker.services.model.PhysicalPersonModel physicalPersonModel = insuranceModel.getPhysicalPersonModel();
    if (physicalPersonModel == null) {
      return null;
    }
    PhysicalPersonModel model = new PhysicalPersonModel();
    model.setIdentificationCode(physicalPersonModel.idnx().value());
    model.setFirstName(physicalPersonModel.firstName());
    model.setLastName(physicalPersonModel.lastName());
    model.setBirthDate(DateUtils.toXMLGregorianCalendar(physicalPersonModel.birthDate()));
    return model;
  }

  public static JuridicalPersonModel createJuridicalPersonModel(BaseInsuranceModel insuranceModel) {
    com.odgi.broker.services.model.JuridicalPersonModel juridicalPersonModel = insuranceModel.getJuridicalPersonModel();
    if (juridicalPersonModel == null) {
      return null;
    }
    JuridicalPersonModel model = new JuridicalPersonModel();
    // TODO: Populate juridical person model fields if required
    return model;
  }

  public static VehicleModel createVehicleModel(BaseInsuranceModel insuranceModel) {
    InsuredVehicleModel insuredVehicleModel = insuranceModel.getInsuredVehicleModel();
    if (insuredVehicleModel == null) {
      return null;
    }
    VehicleModel vehicleModel = new VehicleModel();
    vehicleModel.setRegistrationNumber(insuredVehicleModel.plateNr());
    vehicleModel.setRegistrationCertificateNumber(insuredVehicleModel.registrationCertificateNr());
    return vehicleModel;
  }

  public static EmployeeModel toEmployee(Employee employee) {
    return new EmployeeModel(
      employee.getId(),
      employee.getFirstName(),
      employee.getLastName(),
      employee.getFullName(),
      employee.getIDNP() == null ? null : new IDNX(employee.getIDNP())
    );
  }

  public static InsuredVehicleModel toVehicle(Vehicle vehicle, Vehicle trailer) {
    return new InsuredVehicleModel(
      null,
      vehicle.getRegistrationCertificateNumber(),
      vehicle.getRegistrationNumber(),
      vehicle.getMarkName(),
      vehicle.getModel(),
      Year.of(vehicle.getProductionYear()),
      vehicle.getVinCode(),
      new IDNX(vehicle.getIDNV()),
      vehicle.getEngineNr(),
      trailer == null ? null : trailer.getRegistrationCertificateNumber(),
      trailer == null ? null : trailer.getRegistrationNumber(),
      trailer == null ? null : trailer.getMarkName(),
      trailer == null ? null : trailer.getModel(),
      trailer == null ? null : trailer.getVinCode()
    );
  }

  public static com.odgi.broker.services.model.PhysicalPersonModel toPhysical(Person person) {
    return new com.odgi.broker.services.model.PhysicalPersonModel(
      null,
      person.getFirstName(),
      person.getLastName(),
      person.getFullName(),
      new IDNX(person.getPersonalCode()),
      DateUtils.toLocalDateTime(person.getBirthDate()),
      person.getAddress() == null ? null : new StringJoiner(",", "[", "]")
        .add(person.getAddress().getRegionName())
        .add(person.getAddress().getLocality())
        .add(person.getAddress().getStreet())
        .add(person.getAddress().getHouse())
        .add(person.getAddress().getBlock())
        .add(person.getAddress().getFlat())
        .toString(),
      DateUtils.toLocalDateTime(person.getFirstDrivingLicenseRelease())
      );
  }

  public static com.odgi.broker.services.model.JuridicalPersonModel toJuridical(Person person) {
    return new com.odgi.broker.services.model.JuridicalPersonModel(
      null,
      new IDNX(person.getPersonalCode()),
      person.getLastName(),
      person.getAddress() == null ? null : new StringJoiner(",", "[", "]")
        .add(person.getAddress().getRegionName())
        .add(person.getAddress().getLocality())
        .add(person.getAddress().getStreet())
        .add(person.getAddress().getHouse())
        .add(person.getAddress().getBlock())
        .add(person.getAddress().getFlat())
        .toString(),
      DateUtils.toLocalDateTime(person.getFirstDrivingLicenseRelease())
    );
  }

  public static com.odgi.broker.services.model.CompanyModel toCompany(Company company) {
    return new com.odgi.broker.services.model.CompanyModel(
      new IDNX(company.getCompanyIDNO()),
      company.getName(),
      company.getFullName(),
      company.getAddress(),
      company.getEmail(),
      company.getWebPage(),
      company.getPhone()
    );
  }

}
