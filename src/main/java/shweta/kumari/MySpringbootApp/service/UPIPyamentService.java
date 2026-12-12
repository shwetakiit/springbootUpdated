package shweta.kumari.MySpringbootApp.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class UPIPyamentService implements  PaymentService{
    @Override
    public String processPayment() {
       return "Payment processed using UPI";
    }
}
