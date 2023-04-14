package nycu.winlab.ftc.project.client;

import net.devh.boot.grpc.client.inject.GrpcClient;
import nycu.winlab.ftc.project.lib.Challenge;
import nycu.winlab.ftc.project.lib.VoterName;
import nycu.winlab.ftc.project.lib.eVotingGrpc.eVotingBlockingStub;
import org.springframework.stereotype.Service;

@Service
public class EVotingService {
    @GrpcClient("eVoting")
    private eVotingBlockingStub blockingStub;

    public Challenge preAuth(VoterName name) {
        return blockingStub.preAuth(name);
    }
}
