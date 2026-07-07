package in.rethikraj.SpringBootCoreDemo;

import in.rethikraj.SpringBootCoreDemo.Services.OrderService;
import in.rethikraj.SpringBootCoreDemo.Services.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootCoreDemoApplication {

	public static void main(String[] args) {
        SpringApplication.run(SpringBootCoreDemoApplication.class, args);


        // Don't do like below, instead always let Spring inject dependencies whenever they are needed (like Runner).
//		ApplicationContext context = SpringApplication.run(SpringBootCoreDemoApplication.class, args);
//
//        OrderService orderService = context.getBean("orderService", OrderService.class);
//        orderService.placeOrder();
	}


    // We can define Beans using @Bean here because of @SpringBootApplication has @SpringBootConfiguration. But it is not a good practice
//    @Bean
//    public UserService getUserServiceBean() {
//        return new UserService();
//    }

}
