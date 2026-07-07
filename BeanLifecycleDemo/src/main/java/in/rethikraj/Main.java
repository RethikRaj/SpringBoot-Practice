package in.rethikraj;


import in.rethikraj.Example2SingletonLazyBean.UserService;
import in.rethikraj.Example3PrototypeBean.PaymentSessionService;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        try {
            // Pause execution for 2 seconds (2000 milliseconds)
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.out.println("The sleep was interrupted!");
        }

        // Example 1 : Using Bean
//        OrderService orderService = context.getBean(OrderService.class);
//        orderService.createOrder();


        // Example 2 : Using Singleton Lazy Bean
        // Observe that in example 1 the constructor, aware cb, initialization cb all runs immediately after the container is up but in example 2 the constructor, ... is not executed until the next line

//        UserService us1 = context.getBean(UserService.class);
//        UserService us2 = context.getBean(UserService.class); // constructor,... is not called again as it is singleton
//        System.out.println(us1 == us2);


        // Example 3 : Using Prototype Bean
        // It is by default lazy => the constructor, ... is not executed until any client asks for the object/bean.
        // PreDestory never runs because after init cb is executed the object is handed over to client

//        PaymentSessionService pss1 = context.getBean(PaymentSessionService.class);
//        PaymentSessionService pss2 = context.getBean(PaymentSessionService.class); // constructor, aware cb, init cb all runs again
//        System.out.println(pss1 == pss2);

        // Example 4 : Prototype bean inside a lazy bean

        context.close();
    }
}