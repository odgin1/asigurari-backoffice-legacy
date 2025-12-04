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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
  name = "involved_party",
  indexes = {
  }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class InvolvedParty {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;
  @Column(name = "first_name", length = 50)
  private String firstName;
  @Column(name = "last_name", length = 50)
  private String lastName;
  @Column(name = "full_name", length = 50)
  private String fullName;
  @Column(length = 13, nullable = false, unique = true)
  private String idnx;
  @Column(name = "company_name", length = 100)
  private String companyName;
  @Column(length = 100)
  private String address;
  @Column(name = "birth_date")
  private LocalDateTime birthDate;
  @Column(name = "first_driving_licence_release")
  private LocalDateTime firstDrivingLicenseRelease;
  @Column(name = "created_at")
  private LocalDateTime createdAt;
  @Column(name = "modified_at")
  private LocalDateTime modifiedAt;
}
