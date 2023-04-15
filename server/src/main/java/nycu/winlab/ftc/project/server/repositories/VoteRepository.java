package nycu.winlab.ftc.project.server.repositories;

import nycu.winlab.ftc.project.server.entities.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    boolean existsByVoter_IdAndChoice_Election_Id(Long voterId, Long electionId);
}
