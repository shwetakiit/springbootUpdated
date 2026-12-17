package shweta.kumari.MySpringbootApp.service;

import ch.qos.logback.core.net.SyslogOutputStream;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

@Service
public class BeanLifeCycle {

    static {
        System.out.println("I am static block of bean life cycle class");

    }
    {
        System.out.println("I am instance block of bean life cycle class");
    }

    BeanLifeCycle(){
        System.out.println("Bean has beem created ..I am constructor of BeanLifeCycle");
    }

    @PostConstruct  // PostConstruct method will be executed just after bean creation
    public void beanIsReadyForUse(){
        System.out.println("I am method annoated with postconstructor of BeanLifeCycle");
    }


    public void afterPropertiesSet() {
        System.out.println("3. afterPropertiesSet called");
    }

    public void buisinessLogic(){
        System.out.println("I am business logic method which need to be invoked by bean for calling this method");
    }
    @PreDestroy  //Predestory annoted method called at the end
    public void  destroy(){
        System.out.println("Predesroy method called at last after complete execution");
    }
}
