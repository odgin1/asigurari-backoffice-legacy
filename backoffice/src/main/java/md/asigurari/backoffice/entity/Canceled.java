package md.asigurari.backoffice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Canceled {

  @Column(name = "canceled_date")
  private LocalDateTime canceledDate;
  @Column(name = "canceled_sum", length = 10)
  private BigDecimal canceledSum;
  @Column(name = "canceled_sum_lei", length = 10)
  private BigDecimal canceledSumLei;
  @Column(name = "canceled_coefficient", length = 10)
  private Integer canceledCoefficient;

}
