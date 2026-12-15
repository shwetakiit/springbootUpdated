package shweta.kumari.MySpringbootApp;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component

public class TennisCoach implements  Coach{

    TennisCoach(){
        System.out.println("In constructor:"+this.getClass().getSimpleName());
    }
    @Override
    public String getDailyWorkout() {
        return "Tennis coach workout";
    }
}
