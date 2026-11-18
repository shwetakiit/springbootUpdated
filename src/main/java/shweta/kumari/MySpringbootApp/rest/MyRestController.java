package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import shweta.kumari.MySpringbootApp.service.CompanyService;
import shweta.kumari.MySpringbootApp.service.EmployeeService;

@RestController
public class MyRestController {


    private final CompanyService companyService;
    private  final EmployeeService employeeService;

    //Inject properties for team.name and coach.name
    @Value("${coach.name}")    //Inject properties using @Value
    private String coachName;

    @Value("${team.name}")
    private String teamName;
    @Value("#{10+20}") int noOfTeam;  //It can use for expression langugae

    public MyRestController(CompanyService companyService, EmployeeService employeeService) {
        this.companyService=companyService;
        this.employeeService=employeeService;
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


}

