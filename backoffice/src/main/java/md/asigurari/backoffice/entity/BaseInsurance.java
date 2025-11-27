package md.asigurari.backoffice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
abstract public class BaseInsurance {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;
  @Column(name = "doc_id", length = 20)
  private long documentId;
  @Column(name = "fiscal_doc_nr", length = 10)
  private String fiscalDocumentNumber;
  @Column(name = "contract_nr", length = 20)
  private String contractNr;
  @Column(name = "start_date")
  private LocalDateTime startDate;
  @Column(name = "expire_date")
  private LocalDateTime expireDate;
  @Column(name = "modification_date")
  private LocalDateTime modificationDate;
  @Column(name = "demand_date")
  private LocalDateTime demandDate;
  @Column(name = "premium_date")
  private LocalDateTime premiumDate;
  @Column(name = "payment_date")
  private LocalDateTime paymentDate;
  @Embedded
  private Canceled canceled;
  @OneToOne
  private User user;
  @OneToOne
  private InvolvedParty involvedParty;
  @OneToOne
  private InsuredVehicle insuredVehicle;
  @Column(name = "total_prime_sum", length = 10)
  private BigDecimal totalPrimeSum;
  @Column(name = "prime_sum", length = 10)
  private BigDecimal primeSum;
  @Column(name = "bonus_malus_class", length = 2)
  private int bonusMalusClass;

}
