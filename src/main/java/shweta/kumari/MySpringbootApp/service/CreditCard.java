package shweta.kumari.MySpringbootApp.service;

import org.springframework.stereotype.Component;

@Component
public class CreditCard implements  BankCard{
    @Override
    public String cardType() {
        return "Credit Card";
    }
}
