package shweta.kumari.MySpringbootApp.rest;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;
import shweta.kumari.MySpringbootApp.service.EmailService;

@RestController
public class EmailController {

    EmailService emailService;

    EmailController(EmailService emailService){
      this.emailService=emailService;
    }

    @GetMapping("/sent-mail")
    public String sendMail(){
        return "Email sent";
    }
}
