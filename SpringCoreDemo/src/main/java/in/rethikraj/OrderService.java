package in.rethikraj;

import in.rethikraj.payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    // @Autowired -> Field Injection(Not recommended)
    private final PaymentService paymentService;

    @Autowired
    public OrderService(@Qualifier("card") PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void createOrder() {
        paymentService.pay();

        System.out.println("Order created");
    }
}
