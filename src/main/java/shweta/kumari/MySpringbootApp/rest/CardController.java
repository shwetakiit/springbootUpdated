package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RestController;
import shweta.kumari.MySpringbootApp.service.BankCard;

@RestController
public class CardController {

    CardController(@Qualifier("creditCard")BankCard card, @Qualifier("creditCard") BankCard othercard){
        System.out.println("If bin is singleton return true  with hash code "+(card==othercard));
    }
}
