package com.odgi.broker.services.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class GreenCardInsuranceModel {

  private final GreenCardZoneId greenCardZoneId;
  private final TermInsurancePeriod termInsurancePeriod;
  private final BaseInsuranceModel baseInsuranceModel;

  /**
   * Constructor used for request
   *
   * @param employeeModel        the employee user responsible for using rca services
   * @param brokerModel          the broker on behalf of who issues the insurance policies
   * @param companyModel         the insurance company who issues the insurance policies
   * @param personModel          info about physical person and juridical
   * @param insuredVehicleModel  info about the car
   * @param startDate            the date when insurance is active
   * @param paymentDate          the date when the payment was made
   */
  public GreenCardInsuranceModel(
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    IDNXIdentifiable personModel,
    InsuredVehicleModel insuredVehicleModel,
    LocalDateTime startDate,
    LocalDateTime paymentDate,
    GreenCardZoneId greenCardZoneId,
    TermInsurancePeriod termInsurancePeriod
  ) {
    this(0, null, null, employeeModel, brokerModel, companyModel,
      personModel, insuredVehicleModel,
      startDate, null, paymentDate, null, null, null, greenCardZoneId,
      termInsurancePeriod, null, null, null, null, 0);
  }

  /**
   * Constructor used for response
   *
   * @param documentId           internal identifier of gc system, returned by response
   * @param contractNr           insurance contract number
   * @param brokerModel          info about broker agent
   * @param companyModel         info about insurance company
   * @param personModel          info about physical person and juridical person
   * @param insuredVehicleModel  info about the car
   * @param startDate            the date when insurance is active
   * @param expireDate           the date when insurance expires
   * @param canceledModel        is cancelled
   */
  public GreenCardInsuranceModel(
    long documentId,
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
    GreenCardZoneId greenCardZoneId,
    TermInsurancePeriod termInsurancePeriod,
    CanceledModel canceledModel,
    BigDecimal primeSum,
    BigDecimal totalPrimeSum,
    BigDecimal trailerPrimeSum,
    Integer bonusMalusClass
  ) {
    this.baseInsuranceModel = new BaseInsuranceModel(
      documentId,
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
    this.greenCardZoneId = greenCardZoneId;
    this.termInsurancePeriod = termInsurancePeriod;
  }

  public LocalDateTime getStartDate() {
    return baseInsuranceModel.getStartDate();
  }

  public LocalDateTime getPaymentDate() {
    return baseInsuranceModel.getPaymentDate();
  }

  public GreenCardZoneId getGreenCardZoneId() {
    return greenCardZoneId;
  }

  public TermInsurancePeriod getTermInsurancePeriod() {
    return termInsurancePeriod;
  }

  public LocalDateTime getExpireDate() {
    return baseInsuranceModel.getExpireDate();
  }

  public CanceledModel getCanceledModel() {
    return baseInsuranceModel.getCanceledModel();
  }

  public BaseInsuranceModel getBaseInsuranceModel() {
    return baseInsuranceModel;
  }

  @Override
  public String toString() {
    return "GreenCardInsuranceModel{" +
      "greenCardZoneId=" + greenCardZoneId +
      ", termInsurancePeriod=" + termInsurancePeriod +
      ", baseInsuranceModel=" + baseInsuranceModel +
      '}';
  }
}
