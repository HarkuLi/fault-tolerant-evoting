package nycu.winlab.ftc.project.client;

import com.goterl.lazysodium.LazySodium;
import com.goterl.lazysodium.exceptions.SodiumException;
import com.goterl.lazysodium.utils.KeyPair;
import nycu.winlab.ftc.project.client.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

import java.util.Base64;

@ShellComponent
public class VoterCommands {
    private final UserService userService;
    private final LazySodium lazySodium;

    @Autowired
    public VoterCommands(UserService userService, LazySodium lazySodium) {
        this.userService = userService;
        this.lazySodium = lazySodium;
    }

    @ShellMethod(value = "Generate a key pair for authentication.")
    public String genKeyPair() {
        try {
            KeyPair keyPair = lazySodium.cryptoSignKeypair();
            String publicKey = Base64.getEncoder().encodeToString(keyPair.getPublicKey().getAsBytes());
            String secretKey = Base64.getEncoder().encodeToString(keyPair.getSecretKey().getAsBytes());

            return "Here's your key pair.\n"
                + "Public key: " + publicKey + "\n"
                + "Secret key: " + secretKey;
        } catch (SodiumException e) {
            return "Failed to generate a key pair.\n"
                + "Reason: " + e.getMessage();
        }
    }

    @ShellMethod(value = "Sign in a voter to use commands that requires authentication.")
    public String signIn(
        @ShellOption(value = { "-n" }, help = "voter name") String name,
        @ShellOption(value = { "-k" }, help = "base64 encoded ed25519 secret key") String key
    ) {
        try {
            userService.signIn(name, key);
        } catch (
            UserService.InvalidChallengeException
            | UserService.SignDetachedException
            | UserService.InvalidAuthTokenException e
        ) {
            return "Failed to sign in the voter.\n"
                + "Reason: " + e.getMessage();
        }

        return "Sign in successfully.";
    }
}
