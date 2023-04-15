package nycu.winlab.ftc.project.server.services;

import nycu.winlab.ftc.project.server.entities.Election;
import nycu.winlab.ftc.project.server.repositories.ElectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ElectionService {
    private final ElectionRepository electionRepository;

    @Autowired
    public ElectionService(ElectionRepository electionRepository) {
        this.electionRepository = electionRepository;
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
}
