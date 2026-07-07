package in.rethikraj.Example1SingletonBean;

import org.springframework.stereotype.Component;

@Component("cardPaymentServiceBean")
public class CardPaymentService implements PaymentService {

    public CardPaymentService() {
        System.out.println("CardPaymentService constructor is called");
    }

    @Override
    public void pay() {
        System.out.println("Paying using card...");
    }
}
