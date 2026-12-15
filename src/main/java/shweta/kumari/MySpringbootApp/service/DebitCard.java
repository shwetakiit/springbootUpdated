package shweta.kumari.MySpringbootApp.service;

import org.springframework.stereotype.Component;

@Component
public class DebitCard implements BankCard {
    @Override
    public String cardType() {
        return "Debit card";
    }
}
