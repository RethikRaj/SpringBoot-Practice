package in.rethikraj;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        // Creating a IoC container and telling it the rules on how to manage the objects(beans) using AppConfig
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Using the beans inside the IoC container
        OrderService orderService = context.getBean(OrderService.class);
        orderService.createOrder();

        User u = context.getBean(User.class);
        System.out.println(u.getName() + "->" + u.getAge());
    }
}