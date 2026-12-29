package shweta.kumari.MySpringbootApp.rest;

import org.springframework.web.bind.annotation.*;
import shweta.kumari.MySpringbootApp.entity.Employee;
import shweta.kumari.MySpringbootApp.service.jdbc.EmployeeJdbcService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    EmployeeJdbcService employeeJdbcService;

    EmployeeController(EmployeeJdbcService employeeJdbcService) {
        this.employeeJdbcService = employeeJdbcService;
    }

    @PostMapping
    public int save(@RequestBody Employee employee) {
        return employeeJdbcService.save(employee);
    }

    //Fetch by id
    @GetMapping("/{id}")
    public Employee findById(@PathVariable Long id) {
        return employeeJdbcService.findById(id);

    }

    @DeleteMapping("/{id}")
    public int delete(@PathVariable Long id) {
        return employeeJdbcService.delete(id);
    }
}
