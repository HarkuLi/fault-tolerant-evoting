package nycu.winlab.ftc.project.server.repositories;

import nycu.winlab.ftc.project.server.entities.Election;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ElectionRepository extends JpaRepository<Election, Long> {
}
