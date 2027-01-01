package shweta.kumari.MySpringbootApp.repository.hibernate;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import shweta.kumari.MySpringbootApp.entity.EmployeeDTO;

import java.util.List;

@Repository
public class EmployeeDAO {


    @PersistenceContext
    private EntityManager entityManager;


    //Save Employee

    public EmployeeDTO save(EmployeeDTO employee) {
        getSession().persist(employee);

        return employee;
    }

    //Find Employee by Id

    public EmployeeDTO findById(Long id) {
        return getSession().find(EmployeeDTO.class, id);

    }

    //Find All Employee

    public List<EmployeeDTO> findAllEmployee() {


        //   Type -1
      /*   CriteriaBuilder criteriaBuilder= getSession().getCriteriaBuilder();
         CriteriaQuery<EmployeeDTO> criteriaQuery=criteriaBuilder.createQuery(EmployeeDTO.class);
         Root<EmployeeDTO> root=criteriaQuery.from(EmployeeDTO.class);
         criteriaQuery.select(root);
         Query<EmployeeDTO> query= getSession().createQuery(criteriaQuery);
         return query.getResultList();*/

        //Type-2
        List<EmployeeDTO> employees = getSession().createQuery("FROM EmployeeDTO", EmployeeDTO.class).getResultList();
        return employees;
    }

    //Update Employee
    public EmployeeDTO updateEmployeeDetail(EmployeeDTO employeeDTO) {
        EmployeeDTO existingEmployee = null;
        if (employeeDTO != null && employeeDTO.getId() != null) {
            existingEmployee = getSession().find(EmployeeDTO.class, employeeDTO.getId());

            if (existingEmployee != null) {
                existingEmployee.setName(employeeDTO.getName());
                existingEmployee.setSalary(employeeDTO.getSalary());

            }
        }
        return existingEmployee;
    }

    //Delete Empliyee
    public void delete(Long id) {
        EmployeeDTO existingEmp = getSession().find(EmployeeDTO.class, id);
        if (existingEmp != null) {
            getSession().remove(existingEmp);
        }

    }

    public Session getSession() {

        return entityManager.unwrap(Session.class);

    }
}
