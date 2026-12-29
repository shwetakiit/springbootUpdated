package shweta.kumari.MySpringbootApp.service.jdbc;

import org.springframework.stereotype.Service;
import shweta.kumari.MySpringbootApp.entity.Employee;
import shweta.kumari.MySpringbootApp.repository.jdbc.EmployeeJdbcRepository;

@Service
public class EmployeeJdbcService {

    private final EmployeeJdbcRepository repository;

    public EmployeeJdbcService(EmployeeJdbcRepository repository) {
        this.repository = repository;
    }

    public int save(Employee employee){
        return repository.save(employee);
    }
    public Employee findById(Long id){
        return repository.findById(id);
    }

    public int update(Employee employee){
      return  repository.update(employee);
    }

   public int delete(Long id){
        return repository.delete(id);
   }
}
