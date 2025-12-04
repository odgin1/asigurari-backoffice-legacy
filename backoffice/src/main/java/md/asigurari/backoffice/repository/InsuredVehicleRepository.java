package md.asigurari.backoffice.repository;

import md.asigurari.backoffice.entity.InsuredVehicle;
import md.asigurari.backoffice.entity.InvolvedParty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface InsuredVehicleRepository extends JpaRepository<InsuredVehicle, UUID> {

  Optional<InsuredVehicle> findByVinCode(String vinCode);
}
