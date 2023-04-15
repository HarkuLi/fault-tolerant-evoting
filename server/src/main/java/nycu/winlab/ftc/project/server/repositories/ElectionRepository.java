package nycu.winlab.ftc.project.server.repositories;

import nycu.winlab.ftc.project.server.entities.Election;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;

public interface ElectionRepository extends JpaRepository<Election, Long> {
    Optional<Election> findByNameAndEndAtAfter(String name, Instant endAt);
    Optional<Election> findByName(String name);
}
