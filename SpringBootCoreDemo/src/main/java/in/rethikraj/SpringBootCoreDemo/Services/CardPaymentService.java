package in.rethikraj.SpringBootCoreDemo.Services;

import org.springframework.stereotype.Component;

@Component
public class CardPaymentService implements PaymentService {
    public CardPaymentService() {
        System.out.println("Card Payment Service constructor is called ");
    }

    @Override
    public void pay() {
        System.out.println("Paying via card");
    }
}
