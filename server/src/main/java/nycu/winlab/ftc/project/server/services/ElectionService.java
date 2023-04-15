package nycu.winlab.ftc.project.server.services;

import nycu.winlab.ftc.project.server.entities.Choice;
import nycu.winlab.ftc.project.server.entities.Election;
import nycu.winlab.ftc.project.server.entities.Vote;
import nycu.winlab.ftc.project.server.entities.Voter;
import nycu.winlab.ftc.project.server.repositories.ElectionRepository;
import nycu.winlab.ftc.project.server.repositories.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class ElectionService {
    private final ElectionRepository electionRepository;
    private final VoteRepository voteRepository;

    @Autowired
    public ElectionService(
        ElectionRepository electionRepository,
        VoteRepository voteRepository
    ) {
        this.electionRepository = electionRepository;
        this.voteRepository = voteRepository;
    }

    public void create(
        String name,
        Instant endAt,
        List<String> groupNames,
        List<String> choiceNames
    ) {
        Election election = new Election();
        election.setName(name);
        election.setEndAt(endAt);
        election.addGroups(groupNames);
        election.addChoices(choiceNames);
        electionRepository.save(election);
    }

    public Optional<Election> findOngoing(String name) {
        return electionRepository.findByNameAndEndAtAfter(name, Instant.now());
    }

    public boolean hasCast(Voter voter, Election election) {
        return voteRepository
            .existsByVoter_IdAndChoice_Election_Id(voter.getId(), election.getId());
    }

    public void castVote(Voter voter, Choice choice) {
        Vote vote = new Vote();
        vote.setVoter(voter);
        vote.setChoice(choice);

        voteRepository.save(vote);
    }

    public Optional<Election> findByName(String name) {
        return electionRepository.findByName(name);
    }
}
