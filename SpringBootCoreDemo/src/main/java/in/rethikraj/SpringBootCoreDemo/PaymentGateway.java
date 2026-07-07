package in.rethikraj.SpringBootCoreDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {
    private PaymentGatewayProperties paymentGatewayProperties;

    @Autowired
    public PaymentGateway(PaymentGatewayProperties paymentGatewayProperties) {
        this.paymentGatewayProperties = paymentGatewayProperties;
    }

    public String getType() {
        return paymentGatewayProperties.getType();
    }

    public int getRetryCount() {
        return paymentGatewayProperties.getRetryCount();
    }

    public boolean isEnabled() {
        return paymentGatewayProperties.isEnabled();
    }

    public int getTimeout() {
        return paymentGatewayProperties.getTimeout();
    }

    public void print() {
        System.out.println(getType());
        System.out.println(getRetryCount());
        System.out.println(isEnabled());
        System.out.println(getTimeout());
    }
}
