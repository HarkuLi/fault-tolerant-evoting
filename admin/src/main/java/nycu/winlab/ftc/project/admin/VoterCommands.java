package nycu.winlab.ftc.project.admin;

import nycu.winlab.ftc.project.admin.entities.Voter;
import nycu.winlab.ftc.project.admin.services.VoterService;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

@ShellComponent
public class VoterCommands {
    private final VoterService voterService;

    public VoterCommands(VoterService voterService) {
        this.voterService = voterService;
    }

    @ShellMethod(value = "Register a new voter.")
    public String registerVoter(
        @ShellOption(value = { "-n" }, help = "name") String name,
        @ShellOption(value = { "-g" }, help = "group") String group,
        @ShellOption(value = { "-k" }, help = "ed25519 public key") String publicKey
    ) {
        Voter voter = new Voter();
        voter.setName(name);
        voter.setGroup(group);
        voter.setPublicKey(publicKey);

        try {
            voterService.register(voter);
        } catch (VoterService.ExistentNameException e) {
            return "Failed to register the voter.\n"
                + "Reason: " + e.getMessage();
        }

        return "Register voter with name `" + name + "` successfully.";
    }

    @ShellMethod(value = "Unregister a voter with specific name.")
    public String unregisterVoter(@ShellOption(value = { "-n" }, help = "name") String name) {
        try {
            voterService.unregister(name);
        } catch (VoterService.NonExistentNameException e) {
            return "Failed to unregister the voter.\n"
                + "Reason: " + e.getMessage();
        }

        return "Unregister voter with name `" + name + "` successfully.";
    }
}
