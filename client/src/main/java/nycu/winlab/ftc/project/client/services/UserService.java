package nycu.winlab.ftc.project.client.services;

import com.google.protobuf.ByteString;
import com.goterl.lazysodium.LazySodium;
import com.goterl.lazysodium.exceptions.SodiumException;
import com.goterl.lazysodium.utils.Key;
import net.devh.boot.grpc.client.inject.GrpcClient;
import nycu.winlab.ftc.project.client.models.User;
import nycu.winlab.ftc.project.lib.*;
import nycu.winlab.ftc.project.lib.eVotingGrpc.eVotingBlockingStub;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final LazySodium lazySodium;
    private final User user;

    @GrpcClient("eVoting")
    private eVotingBlockingStub eVotingStub;

    @Autowired
    public UserService(LazySodium lazySodium, User user) {
        this.lazySodium = lazySodium;
        this.user = user;
    }

    /**
     * @param secretKey Base64 encoded ed25519 secret key.
     * @throws InvalidChallengeException if failed to retrieve a valid challenge.
     * @throws SignDetachedException if failed to sign detached signature for the challenge.
     * @throws InvalidAuthTokenException if failed to retrieve a valid authentication token.
     */
    public void signIn(String name, String secretKey) {
        byte[] token = auth(name, secretKey);

        user.setName(name);
        user.setSecretKey(secretKey);
        user.setToken(token);
    }

    /**
     * @return An authentication token.
     */
    private byte[] auth(String name, String secretKey) {
        VoterName voterName = VoterName.newBuilder().setName(name).build();
        ByteString signature = signDetached(challenge(voterName).getValue(), secretKey);
        AuthRequest req = AuthRequest.newBuilder()
            .setName(voterName)
            .setResponse(Response.newBuilder().setValue(signature).build())
            .build();

        ByteString token = eVotingStub.auth(req).getValue();
        if (token.isEmpty()) {
            throw new InvalidAuthTokenException();
        }

        return token.toByteArray();
    }

    private Challenge challenge(VoterName voterName) {
        Challenge challenge = eVotingStub.preAuth(voterName);

        if (challenge.getValue().isEmpty()) {
            throw new InvalidChallengeException();
        }

        return challenge;
    }

    private ByteString signDetached(ByteString message, String secretKey) {
        try {
            String signature = lazySodium.cryptoSignDetached(
                lazySodium.str(message.toByteArray()),
                Key.fromBase64String(secretKey)
            );

            return ByteString.copyFrom(lazySodium.decodeFromString(signature));
        } catch (SodiumException e) {
            throw new SignDetachedException();
        }
    }

    public void refreshToken() {
        if (!user.isSignedIn()) {
            throw new RuntimeException("You can only refresh user token after signing in.");
        }

        try {
            signIn(user.getName(), user.getSecretKey());
        } catch (Exception e) {
            throw new RuntimeException(
                "Failed to refresh user token.\n"
                + "Reason:" + e.getMessage()
            );
        }
    }

    public static class InvalidChallengeException extends RuntimeException {
        public InvalidChallengeException() {
            super("Failed to retrieve a valid challenge from server.");
        }
    }

    public static class SignDetachedException extends RuntimeException {
        public SignDetachedException() {
            super("Failed to sign detached signature for the challenge");
        }
    }

    public static class InvalidAuthTokenException extends RuntimeException {
        public InvalidAuthTokenException() {
            super("Failed to retrieve a valid authentication token from server.");
        }
    }
}
