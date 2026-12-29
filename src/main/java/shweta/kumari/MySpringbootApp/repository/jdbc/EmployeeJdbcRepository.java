package shweta.kumari.MySpringbootApp.repository.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import shweta.kumari.MySpringbootApp.entity.Employee;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class EmployeeJdbcRepository {

    private final JdbcTemplate jdbcTemplate;;

    public EmployeeJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    //Insert record in DB
    public int save(Employee employee){
        String sql= """
                 INSERT INTO EMPLOYEE(name,salary) values(?,?)
                """;

        return jdbcTemplate.update(sql,employee.getName(),employee.getSalary());
    }

   public Employee findById(Long id){
       String sql= """
       SELECT * FROM EMPLOYEE WHERE ID=?  """;
       return jdbcTemplate.queryForObject(sql, new EmployeeRowMapper(),id);

    }

    public int update(Employee employee){
        String sql= """ 
                UPDATE EMPLOYEE  SET NAME=?,salary=? where id=? 
                """;
        return jdbcTemplate.update(sql,employee.getName(),employee.getSalary(),employee.getId());

    }

    // Delete employee
    public int delete(Long id){
        String sql= """
                 DELETE FROM EMPLOYEE WHERE ID=?
                """;

        return jdbcTemplate.update(sql,id);
    }

    private static  class EmployeeRowMapper implements RowMapper<Employee>{

        @Override
        public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
            Employee employee=new Employee();
            employee.setId(rs.getLong("id"));
            employee.setName(rs.getString("name"));
            employee.setSalary(rs.getDouble("salary"));
             return employee;
        }
    }
}
