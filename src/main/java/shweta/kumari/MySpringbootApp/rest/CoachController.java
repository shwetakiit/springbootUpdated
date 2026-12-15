package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import shweta.kumari.MySpringbootApp.Coach;

@RestController


public class CoachController {

    private  Coach  myCoach;

    @Autowired
    CoachController(@Lazy@Qualifier("cricketCoach") Coach coach){ // Either we can intializde during injecting or on class level
       myCoach=coach;
    }

       @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }
}
