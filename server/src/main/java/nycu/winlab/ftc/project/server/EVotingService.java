package nycu.winlab.ftc.project.server;

import com.google.protobuf.ByteString;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import nycu.winlab.ftc.project.lib.AuthRequest;
import nycu.winlab.ftc.project.lib.AuthToken;
import nycu.winlab.ftc.project.lib.Challenge;
import nycu.winlab.ftc.project.lib.VoterName;
import nycu.winlab.ftc.project.server.services.VoterService;
import org.springframework.beans.factory.annotation.Autowired;

import static nycu.winlab.ftc.project.lib.eVotingGrpc.eVotingImplBase;

@GrpcService
public class EVotingService extends eVotingImplBase {
    private final VoterService voterService;

    @Autowired
    public EVotingService(VoterService voterService) {
        this.voterService = voterService;
    }

    @Override
    public void preAuth(VoterName request, StreamObserver<Challenge> responseObserver) {
        Challenge challenge = Challenge.newBuilder()
            .setValue(ByteString.copyFrom(voterService.challenge(request.getName())))
            .build();

        responseObserver.onNext(challenge);
        responseObserver.onCompleted();
    }

    @Override
    public void auth(AuthRequest request, StreamObserver<AuthToken> responseObserver) {
        byte[] token = voterService.auth(
            request.getName().getName(),
            request.getResponse().getValue().toByteArray()
        );

        responseObserver.onNext(AuthToken.newBuilder().setValue(ByteString.copyFrom(token)).build());
        responseObserver.onCompleted();
    }
}
