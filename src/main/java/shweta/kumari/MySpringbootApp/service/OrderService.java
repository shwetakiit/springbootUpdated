package shweta.kumari.MySpringbootApp.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import shweta.kumari.MySpringbootApp.model.Order;
import shweta.kumari.MySpringbootApp.repository.OrderRepository;

@Service
public class OrderService {

    //Field Injection
    @Autowired
    private   OrderRepository orderRepository;

    private EmailNotificationService emailNotificationService;
    private SMSNotificationService smsNotificationService;

    //Setter Injection
    @Autowired
   public void  setEmailService( EmailNotificationService emailService){
        this.emailNotificationService=emailService;
    }
    @Autowired(required = false)// This is optional so we need to handle null check
    public void setSmsNotificationService(SMSNotificationService smsNotificationService){
        this.smsNotificationService=smsNotificationService;
    }

    public Order getOrderById(Long id) {
        return (Order) orderRepository.findById(id)
                .orElseThrow(() ->
                             new RuntimeException("Order not found: " + id));
    }

    public Order createOrder(Order order) {
      Order newOrder=orderRepository.save(order);
        emailNotificationService.sendEmail();
        if(smsNotificationService!=null) {
            smsNotificationService.sentSMS();
        } else {
            System.out.println("SMS service is down");
        }
        return newOrder;
    }
}
