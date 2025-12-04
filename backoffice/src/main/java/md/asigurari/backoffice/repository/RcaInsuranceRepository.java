package md.asigurari.backoffice.repository;

import java.util.Optional;
import java.util.UUID;
import md.asigurari.backoffice.entity.RcaInsurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RcaInsuranceRepository extends JpaRepository<RcaInsurance, UUID> {

  Optional<RcaInsurance> findByDocumentId(long documentId);
}
