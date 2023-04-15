package nycu.winlab.ftc.project.server.services;

import com.goterl.lazysodium.LazySodiumJava;
import com.goterl.lazysodium.utils.Key;
import nycu.winlab.ftc.project.server.entities.Voter;
import nycu.winlab.ftc.project.server.repositories.VoterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

@Service
public class VoterService {
    private final VoterRepository voterRepository;

    private final LazySodiumJava lazySodium;

    @Autowired
    public VoterService(VoterRepository voterRepository, LazySodiumJava lazySodium) {
        this.voterRepository = voterRepository;
        this.lazySodium = lazySodium;
    }

    public byte[] challenge(String name) {
        if (!voterRepository.existsByName(name)) {
            return new byte[0];
        }

        byte[] challenge = lazySodium.randomBytesBuf(32);
        voterRepository.updateChallengeByName(challenge, name);

        return challenge;
    }

    public byte[] auth(String name, byte[] signature) {
        Optional<Voter> optionalVoter = voterRepository.findByName(name);
        if (optionalVoter.isEmpty()) {
            return new byte[0];
        }

        Voter voter = optionalVoter.get();
        if (!verifySignature(voter, signature)) {
            return new byte[0];
        }

        voter.renewAuthToken();
        voterRepository.save(voter);

        return voter.getAuthToken().getBytes(StandardCharsets.UTF_8);
    }

    boolean verifySignature(Voter voter, byte[] signature) {
        byte[] challenge = voter.getChallenge();
        if (challenge.length == 0) {
            return false;
        }

        return lazySodium.cryptoSignVerifyDetached(
            lazySodium.encodeToString(signature),
            lazySodium.str(challenge),
            Key.fromBase64String(voter.getPublicKey())
        );
    }
}
