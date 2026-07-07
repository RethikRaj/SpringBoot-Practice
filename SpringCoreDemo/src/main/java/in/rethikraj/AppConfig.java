package in.rethikraj;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.rethikraj")
public class AppConfig {
    @Bean
    public User createUser() {
        return new User("Rethik", 20);
    }
}
