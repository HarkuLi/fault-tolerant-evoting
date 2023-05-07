package nycu.winlab.ftc.project.server;

import com.google.protobuf.ByteString;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;
import nycu.winlab.ftc.project.lib.*;
import nycu.winlab.ftc.project.server.services.ElectionService;
import nycu.winlab.ftc.project.server.services.VoterService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;

import static nycu.winlab.ftc.project.lib.eVotingGrpc.eVotingImplBase;

@Slf4j
@GrpcService
public class EVotingService extends eVotingImplBase {
    private final VoterService voterService;
    private final ElectionService electionService;

    @Autowired
    public EVotingService(VoterService voterService, ElectionService electionService) {
        this.voterService = voterService;
        this.electionService = electionService;
    }

    @Override
    public void preAuth(VoterName request, StreamObserver<Challenge> responseObserver) {
        log.info("RPC `preAuth` is invoked.");

        Challenge challenge = Challenge.newBuilder()
            .setValue(ByteString.copyFrom(voterService.challenge(request.getName())))
            .build();

        responseObserver.onNext(challenge);
        responseObserver.onCompleted();
    }

    @Override
    public void auth(AuthRequest request, StreamObserver<AuthToken> responseObserver) {
        log.info("RPC `auth` is invoked.");

        byte[] token = voterService.auth(
            request.getName().getName(),
            request.getResponse().getValue().toByteArray()
        );

        responseObserver.onNext(AuthToken.newBuilder().setValue(ByteString.copyFrom(token)).build());
        responseObserver.onCompleted();
    }

    @Override
    public void createElection(Election request, StreamObserver<Status> responseObserver) {
        log.info("RPC `createElection` is invoked.");

        int statusCode;

        if (!voterService.isValidToken(request.getToken().getValue().toByteArray())) {
            statusCode = 1;
        } else if (request.getGroupsList().isEmpty() || request.getChoicesList().isEmpty()) {
            statusCode = 2;
        } else if (!createElectionWithoutException(request)) {
            statusCode = 3;
        } else {
            statusCode = 0;
        }

        responseObserver.onNext(Status.newBuilder().setCode(statusCode).build());
        responseObserver.onCompleted();
    }

    private boolean createElectionWithoutException(Election election) {
        try {
            electionService.create(
                election.getName(),
                Instant.ofEpochSecond(election.getEndDate().getSeconds()),
                election.getGroupsList(),
                election.getChoicesList()
            );

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void castVote(Vote request, StreamObserver<Status> responseObserver) {
        log.info("RPC `castVote` is invoked.");

        int statusCode = castVoteWithoutException(request);

        responseObserver.onNext(Status.newBuilder().setCode(statusCode).build());
        responseObserver.onCompleted();
    }

    private int castVoteWithoutException(Vote vote) {
        var optionalVoter = voterService.findByValidToken(
            vote.getToken().getValue().toByteArray()
        );
        if (optionalVoter.isEmpty()) {
            return 1;
        }
        var voter = optionalVoter.get();

        var optionalElection = electionService.findOngoing(vote.getElectionName());
        if (optionalElection.isEmpty()) {
            return 2;
        }
        var election = optionalElection.get();

        if (!election.hasGroup(voter.getGroup())) {
            return 3;
        }

        var optionalChoice = election.findChoice(vote.getChoiceName());
        if (optionalChoice.isEmpty()) {
            return 5;
        }
        var choice = optionalChoice.get();

        if (electionService.hasCast(voter, election)) {
            return 4;
        }

        electionService.castVote(voter, choice);

        return 0;
    }

    @Override
    public void getResult(ElectionName request, StreamObserver<ElectionResult> responseObserver) {
        log.info("RPC `getResult` is invoked.");

        var optionalElection = electionService.findByName(request.getName());
        if (optionalElection.isEmpty()) {
            respondFailedGetResult(responseObserver, 1);
            return;
        }
        var election = optionalElection.get();

        if (election.isOngoing()) {
            respondFailedGetResult(responseObserver, 2);
            return;
        }

        ElectionResult.Builder resultBuilder = ElectionResult.newBuilder().setStatus(0);
        for (var choice : election.getChoices()) {
            VoteCount voteCount = VoteCount.newBuilder()
                .setChoiceName(choice.getName())
                .setCount(choice.getVotes().size())
                .build();
            resultBuilder.addCounts(voteCount);
        }

        responseObserver.onNext(resultBuilder.build());
        responseObserver.onCompleted();
    }

    private void respondFailedGetResult(
        StreamObserver<ElectionResult> responseObserver,
        int statusCode
    ) {
        responseObserver.onNext(ElectionResult.newBuilder().setStatus(statusCode).build());
        responseObserver.onCompleted();
    }
}
