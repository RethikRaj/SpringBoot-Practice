package in.rethikraj.payment;

import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component // bean name = "cardPaymentService"
@Qualifier("card") // Qualifier label
public class CardPaymentService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Paying via Card");
    }
}
