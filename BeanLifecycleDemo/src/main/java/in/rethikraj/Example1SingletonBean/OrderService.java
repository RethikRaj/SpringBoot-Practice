package in.rethikraj.Example1SingletonBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component("orderServiceBean")
public class OrderService implements BeanNameAware, ApplicationContextAware {
    private PaymentService paymentService;
    private HashMap<Integer, String> orders;

    public OrderService(PaymentService paymentService) {
        System.out.println("OrderService constructor is called");
        this.paymentService = paymentService;
        orders = new HashMap<>();
    }

    // This is a callback . We provide the definition but Spring calls it.
    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name Aware called , Bean Name : " + name);
    }

    // This is also a callback
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application Context Aware called, Application Context : " + applicationContext.getClass().getSimpleName());
    }

    // This is also a callback
    @PostConstruct
    public void initialize() {
        System.out.println("OrderService @Postconstruct(Initialization cb) is called");
        orders.put(1, "Laptop");
        orders.put(2, "SmartPhone");
    }


    public void createOrder() {
        paymentService.pay();
        System.out.println("Available orders : " + orders.get(1) + " , " + orders.get(2));
        System.out.println("Creating order .... Created order");
    }

    //  This is also a callback
    @PreDestroy
    public void destroy() {
        System.out.println("OrderService @Predestroy(Destruction cb) is called");
        orders.clear();
    }
}
