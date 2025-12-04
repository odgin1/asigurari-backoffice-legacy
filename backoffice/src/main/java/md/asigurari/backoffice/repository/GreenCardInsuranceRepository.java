package md.asigurari.backoffice.repository;

import java.util.Optional;
import java.util.UUID;
import md.asigurari.backoffice.entity.GreenCardInsurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GreenCardInsuranceRepository extends JpaRepository<GreenCardInsurance, UUID> {

  Optional<GreenCardInsurance> findByDocumentId(long documentId);
}
