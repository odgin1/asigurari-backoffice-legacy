package md.asigurari.backoffice.entity;

import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "users",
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
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "internal_code")
    private String internalCode;

    @Column(name = "parent_internal_code")
    private String parentInternalCode;

    @Column(name = "parent_user")
    private String parentUser;

    @Column(name = "parent_fullName")
    private String parentFullName;

    @Column(name = "user_name", nullable = false, unique = true)
    private String username;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "contract_nr")
    private String contractNumber;
}
