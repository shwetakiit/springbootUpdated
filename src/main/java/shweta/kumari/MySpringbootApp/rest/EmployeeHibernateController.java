package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import shweta.kumari.MySpringbootApp.entity.EmployeeDTO;
import shweta.kumari.MySpringbootApp.service.hibernate.EmployeeHibernateService;

import java.util.List;

@RestController
@RequestMapping("/hibernate/employees")
public class EmployeeHibernateController {
    @Autowired
    EmployeeHibernateService employeeService;

   @PostMapping
    public EmployeeDTO save(@RequestBody EmployeeDTO employeeDTO){
       System.out.println("salary"+employeeDTO.getSalary());
       return   employeeService.save(employeeDTO);

    }

    //Fetch by id

    @GetMapping("/{id}")
    public EmployeeDTO findById(@PathVariable long id){
       return employeeService.findEmployeeById(id);
    }

    //Fetch all employee
    @GetMapping("/all")
    public List<EmployeeDTO> findAll(){
       return employeeService.findAllEmployee();
    }

    //Update empliyee

    @PutMapping
    public EmployeeDTO updateEmployee(@PathVariable Long id,@RequestBody EmployeeDTO employeeDTO ){
       return  employeeService.updateEmployee(id,employeeDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
       employeeService.deleteEmployee(id);

    }






}
