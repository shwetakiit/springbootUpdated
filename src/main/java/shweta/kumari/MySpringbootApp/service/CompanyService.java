package shweta.kumari.MySpringbootApp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final String companyName;
    private final String companyLocation;
    private final int maxEmployees;
    private final boolean active;
    private final String email;
    private final List<String> departments;


    public CompanyService(
            @Value("${company.name :Default company}") String companyName,
            @Value("${company.location}") String companyLocation,
            @Value("${company.max-employees}") int maxEmploye,
            @Value("${company.active}") boolean active,
            @Value("${company.email}") String email,
            @Value("${company.departments}") List<String> departments) {

        this.companyName = companyName;
        this.companyLocation = companyLocation;
        this.maxEmployees = maxEmploye;
        this.active = active;
        this.email = email;
        this.departments = departments;

        System.out.println("CompanyService Constructor Called");
    }


    public String getCompanyDetails() {

        return "Company Name: " + companyName +
                "\nCompany Location: " + companyLocation +
                "\nMaximum Employees: " + maxEmployees +
                "\nCompany Active: " + active +
                "\nCompany Email: " + email +
                "\n Company Departments" + departments;
    }
}



