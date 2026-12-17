package shweta.kumari.MySpringbootApp;

import org.apache.naming.factory.BeanFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Import;
import shweta.kumari.MySpringbootApp.service.BeanLifeCycle;
import shweta.kumari.notification.NotificationService;
import shweta.kumari.notification.NotificationServiceConfig;

@SpringBootApplication(scanBasePackages = {
		"shweta.kumari.MySpringbootApp",              // Or We can writeonly shweta.kumari  so It will scan both packages
		"shweta.kumari.external"

})
@Import(NotificationServiceConfig.class)
@ConfigurationPropertiesScan
public class MySpringbootAppApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context= SpringApplication.run(MySpringbootAppApplication.class, args);
       BeanLifeCycle beanLifeCycle= context.getBean(BeanLifeCycle.class);
	   beanLifeCycle.buisinessLogic();

	}

}
