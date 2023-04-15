package nycu.winlab.ftc.project.server;

import com.goterl.lazysodium.LazySodiumJava;
import com.goterl.lazysodium.SodiumJava;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.charset.StandardCharsets;

@Configuration
public class BeanConfig {
    @Bean
    public LazySodiumJava lazySodium() {
        return new LazySodiumJava(new SodiumJava(), StandardCharsets.UTF_8);
    }
}
