package shweta.kumari.MySpringbootApp;

import org.springframework.stereotype.Component;

@Component
public class TrackCoach implements  Coach {
    TrackCoach(){
        System.out.println("In constructor:"+this.getClass().getSimpleName());
    }
    @Override
    public String getDailyWorkout() {
        return "Track coach workout";
    }
}
