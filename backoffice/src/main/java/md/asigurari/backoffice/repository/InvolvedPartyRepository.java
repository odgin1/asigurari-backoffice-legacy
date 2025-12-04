package md.asigurari.backoffice.repository;

import md.asigurari.backoffice.entity.InvolvedParty;
import md.asigurari.backoffice.entity.RcaInsurance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface InvolvedPartyRepository extends JpaRepository<InvolvedParty, UUID> {

  Optional<InvolvedParty> findByIdnx(String idnx);

}
