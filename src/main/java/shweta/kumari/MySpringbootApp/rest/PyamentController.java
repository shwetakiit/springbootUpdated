package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shweta.kumari.MySpringbootApp.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PyamentController {

    PaymentService paymentService;

    //Note qualifier dominate @Primary
    public PyamentController( @Qualifier("creditCardPaymentService") PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/process")
    public String processPayment(){
       return paymentService.processPayment();
       // return "Payment successful";
    }
}
