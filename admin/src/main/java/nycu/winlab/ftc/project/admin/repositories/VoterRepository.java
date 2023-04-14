package nycu.winlab.ftc.project.admin.repositories;

import nycu.winlab.ftc.project.admin.entities.Voter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoterRepository extends JpaRepository<Voter, Long> {
    boolean existsByName(String name);
    void deleteByName(String name);
}
