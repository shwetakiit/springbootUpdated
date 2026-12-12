package shweta.kumari.MySpringbootApp.service;

import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService {

    public void sendEmail(){
        System.out.println("Order confirmaton email sent");
    }
}
