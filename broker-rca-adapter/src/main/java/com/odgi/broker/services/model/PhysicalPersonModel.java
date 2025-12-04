package com.odgi.broker.services.model;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public final class PhysicalPersonModel implements IDNXIdentifiable {

  private final UUID id;
  private final @NotNull String firstName;
  private final @NotNull String lastName;
  private final String fullName;
  private final IDNX civilNumber;
  private final LocalDateTime birthDate;
  private final String address;
  private final LocalDateTime firstDrivingLicenseRelease;

  public PhysicalPersonModel(
    UUID id,
    @NotNull String firstName,
    @NotNull String lastName,
    String fullName,
    IDNX civilNumber,
    LocalDateTime birthDate,
    String address,
    LocalDateTime firstDrivingLicenseRelease
  ) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.fullName = fullName;
    this.civilNumber = civilNumber;
    this.birthDate = birthDate;
    this.address = address;
    this.firstDrivingLicenseRelease = firstDrivingLicenseRelease;
  }

  public PhysicalPersonModel(
    @NotNull String firstName,
    @NotNull String lastName
  ) {
    this(null, firstName, lastName, null, null, null, null, null);
  }

  public static PhysicalPersonModel createPerson(
    String name,
    String surname,
    IDNX civilNumber,
    LocalDateTime birthDate
  ) {
    return new PhysicalPersonModel(UUID.randomUUID(), name, surname, null, civilNumber, birthDate, null,  null);
  }

  public UUID id() {
    return id;
  }

  public @NotNull String firstName() {
    return firstName;
  }

  public @NotNull String lastName() {
    return lastName;
  }

  public String fullName() {
    return fullName;
  }

  public String address() {
    return address;
  }

  public LocalDateTime firstDrivingLicenseRelease() {
    return firstDrivingLicenseRelease;
  }

  public IDNX idnx() {
    return civilNumber;
  }

  public LocalDateTime birthDate() {
    return birthDate;
  }

  @Override
  public boolean equals(Object obj) {
    if (obj == this) {
      return true;
    }
    if (obj == null || obj.getClass() != this.getClass()) {
      return false;
    }
    var that = (PhysicalPersonModel) obj;
    return Objects.equals(this.id, that.id) &&
      Objects.equals(this.firstName, that.firstName) &&
      Objects.equals(this.lastName, that.lastName) &&
      Objects.equals(this.civilNumber, that.civilNumber) &&
      Objects.equals(this.birthDate, that.birthDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, firstName, lastName, civilNumber, birthDate);
  }

  @Override
  public String toString() {
    return "PhysicalPersonModel[" +
      "id=" + id + ", " +
      "firstName=" + firstName + ", " +
      "lastName=" + lastName + ", " +
      "civilNumber=" + civilNumber + ", " +
      "birthDate=" + birthDate + ']';
  }
}
