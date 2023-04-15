package nycu.winlab.ftc.project.client.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {
    private String name = "";

    /**
     * Base64 encoded ed25519 private key.
     */
    private String secretKey = "";

    private byte[] token = new byte[0];

    public boolean isSignedIn() {
        return !name.isEmpty() && token.length > 0;
    }
}
