package com.odgi.broker.services.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class RcaInsuranceModel {

  private final Boolean isUnlimitedPersons;
  private final BaseInsuranceModel baseInsuranceModel;

  /**
   * Constructor used for request
   *
   * @param employeeModel        the employee user responsible for using rca services
   * @param brokerModel          the broker on behalf of who issues the insurance policies
   * @param companyModel         the insurance company who issues the insurance policies
   * @param personModel          info about physical person and juridical person
   * @param insuredVehicleModel  info about the car
   * @param startDate            the date when insurance is active
   * @param paymentDate          the date when the payment was made
   */
  public RcaInsuranceModel(
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    IDNXIdentifiable personModel,
    InsuredVehicleModel insuredVehicleModel,
    LocalDateTime startDate,
    LocalDateTime paymentDate
  ) {
    this(0, null, null, employeeModel, brokerModel, companyModel, personModel, insuredVehicleModel, startDate, null,
      paymentDate, null, null, null, null, null, null, null, null, 0);
  }

  /**
   * Constructor used for response
   *
   * @param rcaDocumentId        internal identifier of rca system, returned by response
   * @param contractNr           insurance contract number
   * @param brokerModel          info about broker agent
   * @param companyModel         info about insurance company
   * @param personModel          info about physical person or juridical person
   * @param insuredVehicleModel  info about the car
   * @param startDate            the date when insurance is active
   * @param expireDate           the date when insurance expires
   * @param isUnlimitedPersons   is unlimited
   * @param canceledModel        is cancelled
   */
  public RcaInsuranceModel(
    long rcaDocumentId,
    String contractNr,
    String fiscalDocumentNumber,
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    IDNXIdentifiable personModel,
    InsuredVehicleModel insuredVehicleModel,
    LocalDateTime startDate,
    LocalDateTime expireDate,
    LocalDateTime paymentDate,
    LocalDateTime validationDate,
    LocalDateTime demandDate,
    LocalDateTime premiumDate,
    Boolean isUnlimitedPersons,
    CanceledModel canceledModel,
    BigDecimal primeSum,
    BigDecimal totalPrimeSum,
    BigDecimal trailerPrimeSum,
    int bonusMalusClass
  ) {
    this.baseInsuranceModel = new BaseInsuranceModel(
      rcaDocumentId,
      contractNr,
      fiscalDocumentNumber,
      startDate,
      expireDate,
      paymentDate,
      validationDate,
      demandDate,
      premiumDate,
      employeeModel,
      brokerModel,
      companyModel,
      personModel,
      insuredVehicleModel,
      canceledModel,
      primeSum,
      totalPrimeSum,
      trailerPrimeSum,
      bonusMalusClass
    );
    this.isUnlimitedPersons = isUnlimitedPersons;
    //TODO add Trailer info???
  }

  public LocalDateTime getStartDate() {
    return baseInsuranceModel.getStartDate();
  }

  public LocalDateTime getExpireDate() {
    return baseInsuranceModel.getExpireDate();
  }

  public LocalDateTime getPaymentDate() {
    return baseInsuranceModel.getPaymentDate();
  }

  public Boolean getIsUnlimitedPersons() {
    return isUnlimitedPersons;
  }

  public CanceledModel getCanceledModel() {
    return baseInsuranceModel.getCanceledModel();
  }

  public BaseInsuranceModel getBaseInsuranceModel() {
    return baseInsuranceModel;
  }

  @Override
  public String toString() {
    return "RcaInsuranceModel{" +
      "isUnlimitedPersons=" + isUnlimitedPersons +
      ", baseInsuranceModel=" + baseInsuranceModel +
      '}';
  }
}
