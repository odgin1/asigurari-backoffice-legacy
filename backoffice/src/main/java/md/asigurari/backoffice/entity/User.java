package md.asigurari.backoffice.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
  name = "users",
  uniqueConstraints = {
    @UniqueConstraint(name = "uk_users_idnp", columnNames = "idnp")
  },
  indexes = {
    @Index(name = "idx_users_username", columnList = "user_name", unique = true),
    @Index(name = "idx_users_email", columnList = "email"),
    @Index(name = "idx_users_last_name", columnList = "last_name"),
    @Index(name = "idx_users_first_name", columnList = "first_name")
  }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;
  @Column(name = "internal_code", length = 15, unique = true)
  private String internalCode;
  @Column(name = "rca_data_code", unique = true, length = 15)
  private String rcaDataCode;
  @Column(length = 13, nullable = false, unique = true)
  private String idnp;
  @Column(name = "user_name", nullable = false, unique = true, length = 50)
  private String username;
  @Column(name = "email", length = 50)
  private String email;
  @Column(name = "first_name", length = 50)
  private String firstName;
  @Column(name = "last_name", length = 50)
  private String lastName;
  @Column(name = "full_name", length = 50)
  private String fullName;
  @Column(name = "contract_nr", length = 20)
  private String contractNumber;
  @Column(name = "parent_internal_code", length = 15)
  private String parentInternalCode;
  @Column(name = "parent_user", length = 50)
  private String parentUser;
  @Column(name = "parent_fullName", length = 50)
  private String parentFullName;
  @Column(name = "created_at")
  private LocalDateTime createdAt;
  @Column(name = "modified_at")
  private LocalDateTime modifiedAt;

}
