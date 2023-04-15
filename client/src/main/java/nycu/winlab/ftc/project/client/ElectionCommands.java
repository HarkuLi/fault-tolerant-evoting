package nycu.winlab.ftc.project.client;

import nycu.winlab.ftc.project.client.models.User;
import nycu.winlab.ftc.project.client.services.ElectionService;
import nycu.winlab.ftc.project.client.services.UserService;
import nycu.winlab.ftc.project.lib.VoteCount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.shell.Availability;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellMethodAvailability;
import org.springframework.shell.standard.ShellOption;

import java.util.List;

@ShellComponent
public class ElectionCommands {
    private final User user;
    private final UserService userService;
    private final ElectionService electionService;

    @Autowired
    public ElectionCommands(User user, UserService userService, ElectionService electionService) {
        this.user = user;
        this.userService = userService;
        this.electionService = electionService;
    }

    @ShellMethod("Create an election.")
    @ShellMethodAvailability("isSignedIn")
    public String createElection(
        @ShellOption(value = { "-n" }, help = "name of the election") String name,
        @ShellOption(value = { "-g" }, help = "group names separated by commas") String[] groups,
        @ShellOption(value = { "-c" }, help = "choices separated by commas") String[] choices,
        @ShellOption(value = { "-e" }, help = "end time in Unix time format") Long endAt
    ) {
        userService.refreshToken();

        try {
            electionService.create(name, groups, choices, endAt);

            return "Create election successfully.";
        } catch (ElectionService.CreateElectionException e) {
            return "Failed to create the election.\n"
                + "Reason: " + e.getMessage();
        }
    }

    @ShellMethod("Create a vote.")
    @ShellMethodAvailability("isSignedIn")
    public String castVote(
        @ShellOption(value = { "-e" }, help = "name of the election") String election,
        @ShellOption(value = { "-c" }, help = "choice for the election") String choice
    ) {
        userService.refreshToken();

        try {
            electionService.castVote(election, choice);

            return "Cast vote successfully.";
        } catch (ElectionService.CastVoteException e) {
            return "Failed to cast the vote.\n"
                + "Reason: " + e.getMessage();
        }
    }

    public Availability isSignedIn() {
        return user.isSignedIn()
            ? Availability.available()
            : Availability.unavailable("you haven't signed in");
    }

    @ShellMethod("Get result of a finished election.")
    public String getElectionResult(
        @ShellOption(value = { "-n" }, help = "name of the election") String name
    ) {
        try {
            List<VoteCount> voteCounts = electionService.getResult(name);

            StringBuilder result = new StringBuilder("Here's result of election `")
                .append(name)
                .append("`.\n");

            for (VoteCount voteCount : voteCounts) {
                result.append("`").append(voteCount.getChoiceName()).append("`: ")
                    .append(voteCount.getCount()).append("\n");
            }

            return result.toString();
        } catch (ElectionService.GetResultException e) {
            return "Failed to get result of the election.\n"
                + "Reason: " + e.getMessage();
        }
    }
}
