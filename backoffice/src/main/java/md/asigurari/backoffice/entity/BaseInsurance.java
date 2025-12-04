package md.asigurari.backoffice.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.CascadeType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
abstract public class BaseInsurance {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;
  @Column(name = "doc_id", length = 20, nullable = false, unique = true)
  private long documentId;
  @Column(name = "fiscal_doc_nr", length = 10)
  private String fiscalDocumentNumber;
  @Column(name = "contract_nr", length = 20)
  private String contractNr;
  @Column(name = "start_date")
  private LocalDateTime startDate;
  @Column(name = "expire_date")
  private LocalDateTime expireDate;
  @Column(name = "demand_date")
  private LocalDateTime demandDate;
  @Column(name = "premium_date")
  private LocalDateTime premiumDate;
  @Column(name = "payment_date")
  private LocalDateTime paymentDate;
  @Column(name = "validation_date")
  private LocalDateTime validationDate;
  @Embedded
  private Canceled canceled;
  @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST})
  private User user;
  @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST})
  private InvolvedParty involvedParty;
  @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST})
  private InsuredVehicle insuredVehicle;
  @Column(name = "total_prime_sum", length = 10)
  private BigDecimal totalPrimeSum;
  @Column(name = "prime_sum", length = 10)
  private BigDecimal primeSum;
  @Column(name = "trailer_prime_sum", length = 10)
  private BigDecimal trailerPrimeSum;
  @Column(name = "bonus_malus_class", length = 2)
  private Integer bonusMalusClass;
  @Column(name = "created_at")
  private LocalDateTime createdAt;
  @Column(name = "modified_at")
  private LocalDateTime modifiedAt;
}
