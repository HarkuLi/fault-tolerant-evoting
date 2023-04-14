package nycu.winlab.ftc.project.admin.services;

import nycu.winlab.ftc.project.admin.entities.Voter;
import nycu.winlab.ftc.project.admin.repositories.VoterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VoterService {
    private final VoterRepository repository;

    @Autowired
    public VoterService(VoterRepository voterRepository) {
        this.repository = voterRepository;
    }

    /**
     * @throws ExistentNameException if the name of voter is existent
     */
    public void register(Voter voter) {
        if (repository.existsByName(voter.getName())) {
            throw new ExistentNameException(voter);
        }

        repository.save(voter);
    }

    public static class ExistentNameException extends IllegalArgumentException {
        public ExistentNameException(Voter voter) {
            super("There is already an existent voter with name `" + voter.getName() + "`.");
        }
    }
}
