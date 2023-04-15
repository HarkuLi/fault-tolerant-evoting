package nycu.winlab.ftc.project.server.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "election")
public class Election {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "`name`", nullable = false, unique = true)
    private String name;

    @Column(name = "end_at", nullable = false)
    private Instant endAt;

    @CreationTimestamp
    @Column(name = "created_at")
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    @OneToMany(
        mappedBy = "election",
        cascade = {CascadeType.PERSIST, CascadeType.REMOVE},
        orphanRemoval = true,
        fetch = FetchType.EAGER
    )
    private Set<Group> groups = new LinkedHashSet<>();

    @OneToMany(
        mappedBy = "election",
        cascade = {CascadeType.PERSIST, CascadeType.REMOVE},
        orphanRemoval = true,
        fetch = FetchType.EAGER
    )
    private Set<Choice> choices = new LinkedHashSet<>();

    public void addGroups(List<String> names) {
        for (String name : names) {
            Group group = new Group();
            group.setName(name);
            group.setElection(this);
            groups.add(group);
        }
    }

    public void addChoices(List<String> names) {
        for (String name : names) {
            Choice choice = new Choice();
            choice.setName(name);
            choice.setElection(this);
            choices.add(choice);
        }
    }

    public boolean hasGroup(String groupName) {
        return getGroups().stream().anyMatch(group -> group.getName().equals(groupName));
    }

    public Optional<Choice> findChoice(String choiceName) {
        return getChoices().stream()
            .filter(ele -> ele.getName().equals(choiceName))
            .findFirst();
    }

    public boolean isOngoing() {
        return endAt.isAfter(Instant.now());
    }
}
