package shweta.kumari.MySpringbootApp.config;

import org.springframework.context.annotation.Bean;
import shweta.kumari.MySpringbootApp.service.EmailService;
import shweta.kumari.MySpringbootApp.service.NotifyService;


public class EmailConfig {

    @Bean
    NotifyService notifactionService(){
        System.out.println("Creating NotificationService");
        return  new NotifyService();
    }

    @Bean
    public EmailService emailService(NotifyService notifyService) { // We can inject dependency on annotated bena method
        return new EmailService();
    }
}
