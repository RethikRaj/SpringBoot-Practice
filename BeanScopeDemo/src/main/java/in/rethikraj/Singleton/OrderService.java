package in.rethikraj.Singleton;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    public OrderService() {
        System.out.println("Order Service created");
    }
}
