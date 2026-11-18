package shweta.kumari.MySpringbootApp.service;

import org.springframework.stereotype.Service;
import shweta.kumari.MySpringbootApp.config.EmployeeProperties;


@Service
public class EmployeeService {
    private final EmployeeProperties employeeProperties;

    public EmployeeService(EmployeeProperties employeeProperties) {
        this.employeeProperties = employeeProperties;
    }

    public String getEmployeeDetails() {
        return "EmployeeService{" +
                "name='" + employeeProperties.getName() + '\'' +
                ", id=" + employeeProperties.getId() +
                ", salary=" + employeeProperties.getSalary() +
                ", department='" + employeeProperties.getDepartment() + '\'' +
                '}';
    }
}
