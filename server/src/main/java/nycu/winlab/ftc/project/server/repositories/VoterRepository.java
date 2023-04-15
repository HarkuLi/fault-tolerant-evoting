package nycu.winlab.ftc.project.server.repositories;

import nycu.winlab.ftc.project.server.entities.Voter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.lang.NonNull;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

public interface VoterRepository extends JpaRepository<Voter, Long> {
    boolean existsByName(@NonNull String name);
    Optional<Voter> findByName(String name);
    boolean existsByAuthTokenAndAuthedAtAfter(String authToken, Instant authedAt);
    Optional<Voter> findByAuthTokenAndAuthedAtAfter(String authToken, Instant authedAt);

    @Transactional
    @Modifying
    @Query("update Voter v set v.challenge = ?1 where v.name = ?2")
    void updateChallengeByName(@NonNull byte[] challenge, String name);
}
