package shweta.kumari.MySpringbootApp.service;

import org.springframework.stereotype.Service;

//@Service Remove thi annotation for making sms setter injection optional
public class SMSNotificationService {
    public void sentSMS(){
        System.out.println("Order confirmation email sent");
    }
}
