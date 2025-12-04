package com.odgi.broker.services.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class BaseInsuranceModel {

  private final long documentId;
  private LocalDateTime startDate;
  private LocalDateTime expireDate;
  private LocalDateTime paymentDate;
  private LocalDateTime validationDate;
  private LocalDateTime demandDate;
  private LocalDateTime premiumDate;
  private final String contractNr;
  private final String fiscalDocumentNumber;
  private final EmployeeModel employeeModel;
  private final CompanyModel brokerModel;
  private final CompanyModel companyModel;
  private final IDNXIdentifiable personModel;
  private final InsuredVehicleModel insuredVehicleModel;
  private CanceledModel canceledModel;
  private BigDecimal primeSum;
  private BigDecimal totalPrimeSum;
  private BigDecimal trailerPrimeSum;
  private Integer bonusMalusClass;

  protected BaseInsuranceModel(
    long documentId,
    String contractNr,
    String fiscalDocumentNumber,
    LocalDateTime startDate,
    LocalDateTime expireDate,
    LocalDateTime paymentDate,
    LocalDateTime validationDate,
    LocalDateTime demandDate,
    LocalDateTime premiumDate,
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    IDNXIdentifiable personModel,
    InsuredVehicleModel insuredVehicleModel,
    CanceledModel canceledModel,
    BigDecimal primeSum,
    BigDecimal totalPrimeSum,
    BigDecimal trailerPrimeSum,
    Integer bonusMalusClass
  ) {
    this.documentId = documentId;
    this.contractNr = contractNr;
    this.fiscalDocumentNumber = fiscalDocumentNumber;
    this.startDate = startDate;
    this.expireDate = expireDate;
    this.paymentDate = paymentDate;
    this.validationDate = validationDate;
    this.demandDate = demandDate;
    this.premiumDate = premiumDate;
    this.employeeModel = employeeModel;
    this.brokerModel = brokerModel;
    this.companyModel = companyModel;
    this.personModel = personModel;
    this.insuredVehicleModel = insuredVehicleModel;
    this.canceledModel = canceledModel;
    this.primeSum = primeSum;
    this.totalPrimeSum = totalPrimeSum;
    this.trailerPrimeSum = trailerPrimeSum;
    this.bonusMalusClass = bonusMalusClass;
  }

  protected BaseInsuranceModel(
    long documentId,
    String contractNr,
    String fiscalDocumentNumber,
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    IDNXIdentifiable personModel,
    InsuredVehicleModel insuredVehicleModel
  ) {
    this.documentId = documentId;
    this.contractNr = contractNr;
    this.fiscalDocumentNumber = fiscalDocumentNumber;
    this.employeeModel = employeeModel;
    this.brokerModel = brokerModel;
    this.companyModel = companyModel;
    this.personModel = personModel;
    this.insuredVehicleModel = insuredVehicleModel;
  }

  public long getDocumentId() {
    return documentId;
  }

  public String getContractNr() {
    return contractNr;
  }

  public String getFiscalDocumentNumber() {
    return fiscalDocumentNumber;
  }

  public EmployeeModel getEmployeeModel() {
    return employeeModel;
  }

  public CompanyModel getBrokerModel() {
    return brokerModel;
  }

  public CompanyModel getCompanyModel() {
    return companyModel;
  }

  public String getPersonIdnx() {
    return personModel.idnx().value();
  }

  public PhysicalPersonModel getPhysicalPersonModel() {
    return personModel.isPhysical() ? (PhysicalPersonModel) personModel : null;
  }

  public JuridicalPersonModel getJuridicalPersonModel() {
    return personModel.isJuridical() ? (JuridicalPersonModel) personModel : null;
  }

  public InsuredVehicleModel getInsuredVehicleModel() {
    return insuredVehicleModel;
  }

  public LocalDateTime getStartDate() {
    return startDate;
  }

  public LocalDateTime getExpireDate() {
    return expireDate;
  }

  public LocalDateTime getPaymentDate() {
    return paymentDate;
  }

  public LocalDateTime getValidationDate() {
    return validationDate;
  }

  public LocalDateTime getDemandDate() {
    return demandDate;
  }

  public LocalDateTime getPremiumDate() {
    return premiumDate;
  }

  public BigDecimal getTotalPrimeSum() {
    return totalPrimeSum;
  }

  public BigDecimal getPrimeSum() {
    return primeSum;
  }

  public BigDecimal getTrailerPrimeSum() {
    return trailerPrimeSum;
  }

  public Integer getBonusMalusClass() {
    return bonusMalusClass;
  }

  public CanceledModel getCanceledModel() {
    return canceledModel;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BaseInsuranceModel that = (BaseInsuranceModel) o;
    return documentId == that.documentId && Objects.equals(startDate, that.startDate) && Objects.equals(expireDate, that.expireDate)
      && Objects.equals(paymentDate, that.paymentDate) && Objects.equals(contractNr, that.contractNr) && Objects.equals(employeeModel,
      that.employeeModel) && Objects.equals(brokerModel, that.brokerModel) && Objects.equals(companyModel, that.companyModel)
      && Objects.equals(personModel, that.personModel)
      && Objects.equals(insuredVehicleModel, that.insuredVehicleModel) && Objects.equals(canceledModel, that.canceledModel);
  }

  @Override
  public int hashCode() {
    return Objects.hash(documentId, startDate, expireDate, paymentDate, contractNr, employeeModel, brokerModel, companyModel,
      personModel, insuredVehicleModel, canceledModel);
  }

  @Override
  public String toString() {
    return "BaseInsuranceModel{" +
      "documentId=" + documentId +
      ", startDate=" + startDate +
      ", expireDate=" + expireDate +
      ", paymentDate=" + paymentDate +
      ", contractNr='" + contractNr + '\'' +
      ", employeeModel=" + employeeModel +
      ", brokerModel=" + brokerModel +
      ", companyModel=" + companyModel +
      ", personModel=" + personModel +
      ", insuredVehicleModel=" + insuredVehicleModel +
      ", canceledModel=" + canceledModel +
      '}';
  }
}
