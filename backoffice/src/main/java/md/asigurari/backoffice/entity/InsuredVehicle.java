package md.asigurari.backoffice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.UUID;

@Entity
@Table(
  name = "insured_vehicle",
  indexes = {
  }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class InsuredVehicle {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;
  @Column(name = "registration_certificate_nr", unique = true, length = 20)
  private String registrationCertificateNr;
  @Column(name = "plate_nr", length = 10)
  private String plateNr;
  @Column(length = 20)
  private String brand;
  @Column(length = 20)
  private String model;
  @Column(name = "manufacture_year")
  private Year manufactureYear;
  @Column(name = "vin_code", nullable = false, unique = true, length = 50)
  private String vinCode;
  @Column(name = "engine_nr", length = 50)
  private String engineNr;
  @Column(length = 13, unique = true)
  private String idnv;
  @Column(name = "trailer_registration_certificate_nr", unique = true, length = 20)
  private String trailerRegistrationCertificateNr;
  @Column(name = "trailer_plate_nr", length = 10)
  private String trailerPlateNr;
  @Column(name = "trailer_brand", length = 20)
  private String trailerBrand;
  @Column(name = "trailer_model", length = 20)
  private String trailerModel;
  @Column(name = "trailer_vin_code", unique = true, length = 50)
  private String trailerVinCode;
  @Column(name = "created_at")
  private LocalDateTime createdAt;
  @Column(name = "modified_at")
  private LocalDateTime modifiedAt;
}
