package shweta.kumari.MySpringbootApp;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class CricketCoach  implements  Coach {
    CricketCoach(){
        System.out.println("In constructor:"+this.getClass().getSimpleName());
    }
    public String getDailyWorkout() {
        return "Practice fast bowling for 15 minute";
    }
}
