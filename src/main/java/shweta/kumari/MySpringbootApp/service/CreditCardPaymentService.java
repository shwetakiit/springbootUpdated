package shweta.kumari.MySpringbootApp.service;

import org.springframework.stereotype.Service;

@Service
public class CreditCardPaymentService implements  PaymentService{
    @Override
    public String processPayment() {
        return "Payment processing using credit card";

    }
}
