package nycu.wiblab.ftc.project.server;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import nycu.wiblab.ftc.project.lib.Challenge;
import nycu.wiblab.ftc.project.lib.VoterName;

import static nycu.wiblab.ftc.project.lib.eVotingGrpc.eVotingImplBase;

@GrpcService
public class EVotingService extends eVotingImplBase {

    @Override
    public void preAuth(VoterName request, StreamObserver<Challenge> responseObserver) {
        responseObserver.onNext(Challenge.newBuilder().setValue(request.getNameBytes()).build());
        responseObserver.onCompleted();
    }

}
