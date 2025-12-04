package md.asigurari.backoffice.repository;

import java.util.Optional;
import md.asigurari.backoffice.entity.DataSyncJobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataSyncJobStatusRepository extends JpaRepository<DataSyncJobStatus, String> {

  Optional<DataSyncJobStatus> findByJobName(String jobName);
}
