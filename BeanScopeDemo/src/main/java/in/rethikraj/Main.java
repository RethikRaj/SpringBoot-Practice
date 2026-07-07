package in.rethikraj;

import in.rethikraj.Singleton.ExampleService;
import in.rethikraj.Singleton.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Example 1 :
//        OrderService orderServiceOne = context.getBean(OrderService.class);
//        OrderService orderServiceTwo = context.getBean(OrderService.class);
//        System.out.println(orderServiceOne == orderServiceTwo);

        // Example 2 : To illustrate SingletonScope = One Object per Bean Definition
        ExampleService exampleServiceOne = context.getBean("es1", ExampleService.class);
        ExampleService exampleServiceTwo = context.getBean("es2",ExampleService.class);

        System.out.println(exampleServiceOne == exampleServiceTwo);
    }
}