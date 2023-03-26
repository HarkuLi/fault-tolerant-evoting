package nycu.wiblab.ftc.project.client;

import io.grpc.StatusRuntimeException;
import nycu.wiblab.ftc.project.lib.Challenge;
import nycu.wiblab.ftc.project.lib.VoterName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class TestConnectionRunner implements ApplicationRunner {
    @Autowired
    private EVotingService eVotingService;

    @Override
    public void run(ApplicationArguments args) {
        VoterName name = VoterName.newBuilder().setName("test").build();

        try {
            Challenge challenge = eVotingService.preAuth(name);

            System.out.printf(
                "Called remote PreAuth() with name `%s` and received challenge `%s`.%n",
                name.getName(),
                challenge.getValue()
            );
        } catch (StatusRuntimeException e) {
            System.out.printf(
                "Failed to call remote PreAuth() with name `%s`: { %s }%n",
                name.getName(),
                e.getStatus().getCause().getMessage()
            );
        }
    }
}
