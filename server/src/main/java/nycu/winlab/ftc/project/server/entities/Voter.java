package nycu.winlab.ftc.project.server.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "voter")
public class Voter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "`name`", nullable = false, unique = true)
    private String name;

    @Column(name = "`group`", nullable = false)
    private String group;

    @Column(name = "public_key", nullable = false, length = 127)
    private String publicKey;

    @CreationTimestamp
    @Column(name = "created_at")
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    @Lob
    @Column(name = "challenge")
    private byte[] challenge;

    @Column(name = "auth_token", unique = true)
    private String authToken;

    @Column(name = "authed_at")
    private Instant authedAt;

    public void renewAuthToken() {
        authToken = UUID.randomUUID().toString();
        authedAt = Instant.now();
    }
}
