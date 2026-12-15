package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import shweta.kumari.MySpringbootApp.Coach;
import shweta.kumari.MySpringbootApp.service.CompanyService;
import shweta.kumari.MySpringbootApp.service.EmployeeService;
import shweta.kumari.MySpringbootApp.service.StudentService;
import shweta.kumari.external.PaymentService;
import shweta.kumari.notification.NotificationService;

@RestController
public class MyRestController {


    private final CompanyService companyService;
    private  final EmployeeService employeeService;
    private  final StudentService studentService;
    @Autowired
    private PaymentService paymentService;

    //private final Coach myCoach;

    //Inject properties for team.name and coach.name
    @Value("${coach.name}")    //Inject properties using @Value
    private String coachName;

    @Value("${team.name}")
    private String teamName;
    @Value("#{10+20}") int noOfTeam;  //It can use for expression langugae

    @Autowired // It is optional If we have only one constructor
    public MyRestController(CompanyService companyService, EmployeeService employeeService, StudentService studentService/* Coach myCoach*/) {
        this.companyService=companyService;
        this.employeeService=employeeService;
        this.studentService = studentService;
        //this.myCoach = myCoach;
    }


    @GetMapping("/teaminfo")
    public String teamInfo(){
     return  "Team Name"+teamName+" and coach name"+coachName+ "No of team is "+noOfTeam;
    }


    @GetMapping("/")
    public String sayHello(){
        return "Hello shweta";
    }

    @GetMapping("/workout")
    public String workOut(){
        return "Run1 5k";
    }

    @GetMapping("/company")
    public String getCompanyDetails() {
        return companyService.getCompanyDetails();
    }
    @GetMapping("/employee")
    public String getEmployeeDetail(){
        return employeeService.getEmployeeDetails();
    }

    @GetMapping("/student")

    public String getStudentDetails(){
        return studentService.getStudentDetails();
    }

/*    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }*/
    @GetMapping("/payment")
    public String processPayment(){
        return paymentService.processPayment();
    }


}

