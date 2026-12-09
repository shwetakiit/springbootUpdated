package shweta.kumari.MySpringbootApp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import shweta.kumari.notification.NotificationService;


@RestController("/notification")
public class NotificationController {

    private  NotificationService notificationService; //Bean has created in Notification Configuration class so no need to use @Autowire /

    NotificationController(NotificationService notificationService){
        this.notificationService=notificationService;
    }
    @GetMapping("/notification")
    public String notification(){
      return notificationService.sendNotification();
    }
}
