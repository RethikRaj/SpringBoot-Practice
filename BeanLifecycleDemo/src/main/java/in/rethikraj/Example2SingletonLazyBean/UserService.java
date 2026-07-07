package in.rethikraj.Example2SingletonLazyBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class UserService implements BeanNameAware {
    public UserService() {
        System.out.println("UserService constructor is called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name Aware called , Bean Name : " + name);
    }

    @PostConstruct
    public void initialize() {
        System.out.println("UserService @PostConstruct called");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("UserService @PreDestory called");
    }
}
