package shweta.kumari.MySpringbootApp.service.hibernate;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import shweta.kumari.MySpringbootApp.entity.EmployeeDTO;
import shweta.kumari.MySpringbootApp.repository.hibernate.EmployeeDAO;

import java.util.List;

@Service
public class EmployeeHibernateService {

    private final EmployeeDAO employeeDAO;

    public EmployeeHibernateService(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @Transactional
    public EmployeeDTO save(EmployeeDTO employeeDTO){
        return employeeDAO.save(employeeDTO);
    }

    @Transactional(readOnly=true)
    public EmployeeDTO findEmployeeById(Long id){
        return employeeDAO.findById(id);
    }

    @Transactional
    public List<EmployeeDTO> findAllEmployee(){
        return employeeDAO.findAllEmployee();
    }

    @Transactional
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employee){
        employee.setId(id);
       return  employeeDAO.updateEmployeeDetail(employee);
    }

    @Transactional
    public void deleteEmployee(Long id){
        employeeDAO.delete(id);
    }

}
