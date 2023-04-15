package nycu.winlab.ftc.project.client;

import com.goterl.lazysodium.LazySodium;
import com.goterl.lazysodium.LazySodiumJava;
import com.goterl.lazysodium.SodiumJava;
import nycu.winlab.ftc.project.client.models.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.charset.StandardCharsets;

@Configuration
public class BeanConfig {
    @Bean
    public User user() {
        return new User();
    }

    @Bean
    public LazySodium lazySodium() {
        return new LazySodiumJava(new SodiumJava(), StandardCharsets.UTF_8);
    }
}
