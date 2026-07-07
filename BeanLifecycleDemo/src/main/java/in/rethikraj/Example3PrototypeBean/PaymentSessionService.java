package in.rethikraj.Example3PrototypeBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PaymentSessionService implements BeanNameAware {
    public PaymentSessionService() {
        System.out.println("Constructor of Payment Session Service is called ");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name Aware called , Bean Name : " + name);
    }

    @PostConstruct
    public void initialize() {
        System.out.println("PaymentSessionService @PostConstruct called");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("PaymentSessionService @PreDestory called");
    }
}
