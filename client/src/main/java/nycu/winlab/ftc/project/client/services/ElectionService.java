package nycu.winlab.ftc.project.client.services;

import com.google.protobuf.ByteString;
import com.google.protobuf.Timestamp;
import net.devh.boot.grpc.client.inject.GrpcClient;
import nycu.winlab.ftc.project.client.models.User;
import nycu.winlab.ftc.project.lib.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ElectionService {
    private final User user;

    @GrpcClient("eVoting")
    private eVotingGrpc.eVotingBlockingStub eVotingStub;

    @Autowired
    public ElectionService(User user) {
        this.user = user;
    }

    public void create(
        String name,
        String[] groups,
        String[] choices,
        Long endAt
    ) throws CreateElectionException {
        Election election = Election.newBuilder()
            .setName(name)
            .addAllGroups(Arrays.asList(groups))
            .addAllChoices(Arrays.asList(choices))
            .setEndDate(Timestamp.newBuilder().setSeconds(endAt).build())
            .setToken(AuthToken.newBuilder().setValue(ByteString.copyFrom(user.getToken())))
            .build();

        Status status = eVotingStub.createElection(election);
        if (status.getCode() != 0) {
            throw new CreateElectionException(status);
        }
    }

    public static class CreateElectionException extends Exception {
        public CreateElectionException(Status status) {
            super(switch (status.getCode()) {
                case 1 -> "Invalid authentication token.";
                case 2 -> "Missing groups or choices specification (at least one group and one choice should be listed for the election).";
                default -> "Unknown error.";
            });
        }
    }

    public void castVote(String electionName, String choiceName) throws CastVoteException {
        Vote vote = Vote.newBuilder()
            .setElectionName(electionName)
            .setChoiceName(choiceName)
            .setToken(AuthToken.newBuilder().setValue(ByteString.copyFrom(user.getToken())))
            .build();

        Status status = eVotingStub.castVote(vote);
        if (status.getCode() != 0) {
            throw new CastVoteException(status);
        }
    }

    public static class CastVoteException extends Exception {
        public CastVoteException(Status status) {
            super(switch (status.getCode()) {
                case 1 -> "Invalid authentication token.";
                case 2 -> "Invalid election name.";
                case 3 -> "The voter's group is not allowed in the election.";
                case 4 -> "A previous vote has been cast.";
                case 5 -> "Invalid choice.";
                default -> "Unknown error.";
            });
        }
    }

    public List<VoteCount> getResult(String name) throws GetResultException {
        ElectionName electionName = ElectionName.newBuilder().setName(name).build();

        ElectionResult result = eVotingStub.getResult(electionName);
        if (result.getStatus() != 0) {
            throw new GetResultException(result);
        }

        return result.getCountsList();
    }

    public static class GetResultException extends Exception {
        public GetResultException(ElectionResult result) {
            super(switch (result.getStatus()) {
                case 1 -> "Non-existent election.";
                case 2 -> "The election is still ongoing. Election result is not available yet.";
                default -> "Unknown error.";
            });
        }
    }
}
