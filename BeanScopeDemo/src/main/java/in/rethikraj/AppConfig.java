package in.rethikraj;

import in.rethikraj.Singleton.ExampleService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

    @Bean("es1")
    public ExampleService getExampleServiceOne() {
        return new ExampleService();
    }

    @Bean("es2")
    public ExampleService getExampleServiceTwo() {
        return new ExampleService();
    }
}
