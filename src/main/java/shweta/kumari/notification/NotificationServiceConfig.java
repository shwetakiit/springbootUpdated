package shweta.kumari.notification;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationServiceConfig {

    @Bean  //Here, @Bean tells Spring to register the returned NotificationService object as a bean.
    public NotificationService getNotificationService(){
        return new NotificationService();
    }
}
