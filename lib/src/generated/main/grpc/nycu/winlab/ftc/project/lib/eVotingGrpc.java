package nycu.winlab.ftc.project.lib;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.42.1)",
    comments = "Source: evoting.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class eVotingGrpc {

  private eVotingGrpc() {}

  public static final String SERVICE_NAME = "voting.eVoting";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.VoterName,
      nycu.winlab.ftc.project.lib.Challenge> getPreAuthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreAuth",
      requestType = nycu.winlab.ftc.project.lib.VoterName.class,
      responseType = nycu.winlab.ftc.project.lib.Challenge.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.VoterName,
      nycu.winlab.ftc.project.lib.Challenge> getPreAuthMethod() {
    io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.VoterName, nycu.winlab.ftc.project.lib.Challenge> getPreAuthMethod;
    if ((getPreAuthMethod = eVotingGrpc.getPreAuthMethod) == null) {
      synchronized (eVotingGrpc.class) {
        if ((getPreAuthMethod = eVotingGrpc.getPreAuthMethod) == null) {
          eVotingGrpc.getPreAuthMethod = getPreAuthMethod =
              io.grpc.MethodDescriptor.<nycu.winlab.ftc.project.lib.VoterName, nycu.winlab.ftc.project.lib.Challenge>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreAuth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.VoterName.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.Challenge.getDefaultInstance()))
              .setSchemaDescriptor(new eVotingMethodDescriptorSupplier("PreAuth"))
              .build();
        }
      }
    }
    return getPreAuthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.AuthRequest,
      nycu.winlab.ftc.project.lib.AuthToken> getAuthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Auth",
      requestType = nycu.winlab.ftc.project.lib.AuthRequest.class,
      responseType = nycu.winlab.ftc.project.lib.AuthToken.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.AuthRequest,
      nycu.winlab.ftc.project.lib.AuthToken> getAuthMethod() {
    io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.AuthRequest, nycu.winlab.ftc.project.lib.AuthToken> getAuthMethod;
    if ((getAuthMethod = eVotingGrpc.getAuthMethod) == null) {
      synchronized (eVotingGrpc.class) {
        if ((getAuthMethod = eVotingGrpc.getAuthMethod) == null) {
          eVotingGrpc.getAuthMethod = getAuthMethod =
              io.grpc.MethodDescriptor.<nycu.winlab.ftc.project.lib.AuthRequest, nycu.winlab.ftc.project.lib.AuthToken>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Auth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.AuthRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.AuthToken.getDefaultInstance()))
              .setSchemaDescriptor(new eVotingMethodDescriptorSupplier("Auth"))
              .build();
        }
      }
    }
    return getAuthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.Election,
      nycu.winlab.ftc.project.lib.Status> getCreateElectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateElection",
      requestType = nycu.winlab.ftc.project.lib.Election.class,
      responseType = nycu.winlab.ftc.project.lib.Status.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.Election,
      nycu.winlab.ftc.project.lib.Status> getCreateElectionMethod() {
    io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.Election, nycu.winlab.ftc.project.lib.Status> getCreateElectionMethod;
    if ((getCreateElectionMethod = eVotingGrpc.getCreateElectionMethod) == null) {
      synchronized (eVotingGrpc.class) {
        if ((getCreateElectionMethod = eVotingGrpc.getCreateElectionMethod) == null) {
          eVotingGrpc.getCreateElectionMethod = getCreateElectionMethod =
              io.grpc.MethodDescriptor.<nycu.winlab.ftc.project.lib.Election, nycu.winlab.ftc.project.lib.Status>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateElection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.Election.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.Status.getDefaultInstance()))
              .setSchemaDescriptor(new eVotingMethodDescriptorSupplier("CreateElection"))
              .build();
        }
      }
    }
    return getCreateElectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.Vote,
      nycu.winlab.ftc.project.lib.Status> getCastVoteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CastVote",
      requestType = nycu.winlab.ftc.project.lib.Vote.class,
      responseType = nycu.winlab.ftc.project.lib.Status.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.Vote,
      nycu.winlab.ftc.project.lib.Status> getCastVoteMethod() {
    io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.Vote, nycu.winlab.ftc.project.lib.Status> getCastVoteMethod;
    if ((getCastVoteMethod = eVotingGrpc.getCastVoteMethod) == null) {
      synchronized (eVotingGrpc.class) {
        if ((getCastVoteMethod = eVotingGrpc.getCastVoteMethod) == null) {
          eVotingGrpc.getCastVoteMethod = getCastVoteMethod =
              io.grpc.MethodDescriptor.<nycu.winlab.ftc.project.lib.Vote, nycu.winlab.ftc.project.lib.Status>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CastVote"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.Vote.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.Status.getDefaultInstance()))
              .setSchemaDescriptor(new eVotingMethodDescriptorSupplier("CastVote"))
              .build();
        }
      }
    }
    return getCastVoteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.ElectionName,
      nycu.winlab.ftc.project.lib.ElectionResult> getGetResultMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetResult",
      requestType = nycu.winlab.ftc.project.lib.ElectionName.class,
      responseType = nycu.winlab.ftc.project.lib.ElectionResult.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.ElectionName,
      nycu.winlab.ftc.project.lib.ElectionResult> getGetResultMethod() {
    io.grpc.MethodDescriptor<nycu.winlab.ftc.project.lib.ElectionName, nycu.winlab.ftc.project.lib.ElectionResult> getGetResultMethod;
    if ((getGetResultMethod = eVotingGrpc.getGetResultMethod) == null) {
      synchronized (eVotingGrpc.class) {
        if ((getGetResultMethod = eVotingGrpc.getGetResultMethod) == null) {
          eVotingGrpc.getGetResultMethod = getGetResultMethod =
              io.grpc.MethodDescriptor.<nycu.winlab.ftc.project.lib.ElectionName, nycu.winlab.ftc.project.lib.ElectionResult>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetResult"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.ElectionName.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  nycu.winlab.ftc.project.lib.ElectionResult.getDefaultInstance()))
              .setSchemaDescriptor(new eVotingMethodDescriptorSupplier("GetResult"))
              .build();
        }
      }
    }
    return getGetResultMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static eVotingStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<eVotingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<eVotingStub>() {
        @java.lang.Override
        public eVotingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new eVotingStub(channel, callOptions);
        }
      };
    return eVotingStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static eVotingBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<eVotingBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<eVotingBlockingStub>() {
        @java.lang.Override
        public eVotingBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new eVotingBlockingStub(channel, callOptions);
        }
      };
    return eVotingBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static eVotingFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<eVotingFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<eVotingFutureStub>() {
        @java.lang.Override
        public eVotingFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new eVotingFutureStub(channel, callOptions);
        }
      };
    return eVotingFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class eVotingImplBase implements io.grpc.BindableService {

    /**
     */
    public void preAuth(nycu.winlab.ftc.project.lib.VoterName request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Challenge> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreAuthMethod(), responseObserver);
    }

    /**
     */
    public void auth(nycu.winlab.ftc.project.lib.AuthRequest request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.AuthToken> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuthMethod(), responseObserver);
    }

    /**
     */
    public void createElection(nycu.winlab.ftc.project.lib.Election request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Status> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateElectionMethod(), responseObserver);
    }

    /**
     */
    public void castVote(nycu.winlab.ftc.project.lib.Vote request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Status> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCastVoteMethod(), responseObserver);
    }

    /**
     */
    public void getResult(nycu.winlab.ftc.project.lib.ElectionName request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.ElectionResult> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetResultMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPreAuthMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                nycu.winlab.ftc.project.lib.VoterName,
                nycu.winlab.ftc.project.lib.Challenge>(
                  this, METHODID_PRE_AUTH)))
          .addMethod(
            getAuthMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                nycu.winlab.ftc.project.lib.AuthRequest,
                nycu.winlab.ftc.project.lib.AuthToken>(
                  this, METHODID_AUTH)))
          .addMethod(
            getCreateElectionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                nycu.winlab.ftc.project.lib.Election,
                nycu.winlab.ftc.project.lib.Status>(
                  this, METHODID_CREATE_ELECTION)))
          .addMethod(
            getCastVoteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                nycu.winlab.ftc.project.lib.Vote,
                nycu.winlab.ftc.project.lib.Status>(
                  this, METHODID_CAST_VOTE)))
          .addMethod(
            getGetResultMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                nycu.winlab.ftc.project.lib.ElectionName,
                nycu.winlab.ftc.project.lib.ElectionResult>(
                  this, METHODID_GET_RESULT)))
          .build();
    }
  }

  /**
   */
  public static final class eVotingStub extends io.grpc.stub.AbstractAsyncStub<eVotingStub> {
    private eVotingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected eVotingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new eVotingStub(channel, callOptions);
    }

    /**
     */
    public void preAuth(nycu.winlab.ftc.project.lib.VoterName request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Challenge> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPreAuthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void auth(nycu.winlab.ftc.project.lib.AuthRequest request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.AuthToken> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createElection(nycu.winlab.ftc.project.lib.Election request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Status> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateElectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void castVote(nycu.winlab.ftc.project.lib.Vote request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Status> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCastVoteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getResult(nycu.winlab.ftc.project.lib.ElectionName request,
        io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.ElectionResult> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetResultMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class eVotingBlockingStub extends io.grpc.stub.AbstractBlockingStub<eVotingBlockingStub> {
    private eVotingBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected eVotingBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new eVotingBlockingStub(channel, callOptions);
    }

    /**
     */
    public nycu.winlab.ftc.project.lib.Challenge preAuth(nycu.winlab.ftc.project.lib.VoterName request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPreAuthMethod(), getCallOptions(), request);
    }

    /**
     */
    public nycu.winlab.ftc.project.lib.AuthToken auth(nycu.winlab.ftc.project.lib.AuthRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuthMethod(), getCallOptions(), request);
    }

    /**
     */
    public nycu.winlab.ftc.project.lib.Status createElection(nycu.winlab.ftc.project.lib.Election request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateElectionMethod(), getCallOptions(), request);
    }

    /**
     */
    public nycu.winlab.ftc.project.lib.Status castVote(nycu.winlab.ftc.project.lib.Vote request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCastVoteMethod(), getCallOptions(), request);
    }

    /**
     */
    public nycu.winlab.ftc.project.lib.ElectionResult getResult(nycu.winlab.ftc.project.lib.ElectionName request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetResultMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class eVotingFutureStub extends io.grpc.stub.AbstractFutureStub<eVotingFutureStub> {
    private eVotingFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected eVotingFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new eVotingFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<nycu.winlab.ftc.project.lib.Challenge> preAuth(
        nycu.winlab.ftc.project.lib.VoterName request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPreAuthMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<nycu.winlab.ftc.project.lib.AuthToken> auth(
        nycu.winlab.ftc.project.lib.AuthRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<nycu.winlab.ftc.project.lib.Status> createElection(
        nycu.winlab.ftc.project.lib.Election request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateElectionMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<nycu.winlab.ftc.project.lib.Status> castVote(
        nycu.winlab.ftc.project.lib.Vote request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCastVoteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<nycu.winlab.ftc.project.lib.ElectionResult> getResult(
        nycu.winlab.ftc.project.lib.ElectionName request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetResultMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PRE_AUTH = 0;
  private static final int METHODID_AUTH = 1;
  private static final int METHODID_CREATE_ELECTION = 2;
  private static final int METHODID_CAST_VOTE = 3;
  private static final int METHODID_GET_RESULT = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final eVotingImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(eVotingImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PRE_AUTH:
          serviceImpl.preAuth((nycu.winlab.ftc.project.lib.VoterName) request,
              (io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Challenge>) responseObserver);
          break;
        case METHODID_AUTH:
          serviceImpl.auth((nycu.winlab.ftc.project.lib.AuthRequest) request,
              (io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.AuthToken>) responseObserver);
          break;
        case METHODID_CREATE_ELECTION:
          serviceImpl.createElection((nycu.winlab.ftc.project.lib.Election) request,
              (io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Status>) responseObserver);
          break;
        case METHODID_CAST_VOTE:
          serviceImpl.castVote((nycu.winlab.ftc.project.lib.Vote) request,
              (io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.Status>) responseObserver);
          break;
        case METHODID_GET_RESULT:
          serviceImpl.getResult((nycu.winlab.ftc.project.lib.ElectionName) request,
              (io.grpc.stub.StreamObserver<nycu.winlab.ftc.project.lib.ElectionResult>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class eVotingBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    eVotingBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return nycu.winlab.ftc.project.lib.EVotingProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("eVoting");
    }
  }

  private static final class eVotingFileDescriptorSupplier
      extends eVotingBaseDescriptorSupplier {
    eVotingFileDescriptorSupplier() {}
  }

  private static final class eVotingMethodDescriptorSupplier
      extends eVotingBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    eVotingMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (eVotingGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new eVotingFileDescriptorSupplier())
              .addMethod(getPreAuthMethod())
              .addMethod(getAuthMethod())
              .addMethod(getCreateElectionMethod())
              .addMethod(getCastVoteMethod())
              .addMethod(getGetResultMethod())
              .build();
        }
      }
    }
    return result;
  }
}
