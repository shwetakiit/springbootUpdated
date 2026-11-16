package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

    //Inject properties for team.name and coach.name
    @Value("${coach.name}")    //Inject properties using @Value
    private String coachName;

    @Value("${team.name}")
    private String teamName;


    @GetMapping("/teaminfo")
    public String teamInfo(){
     return  "Team Name"+teamName+" and coach name"+coachName;
    }


    @GetMapping("/")
    public String sayHello(){
        return "Hello shwet";
    }

    @GetMapping("/workout")
    public String workOut(){
        return "Run1 5k";
    }
}

