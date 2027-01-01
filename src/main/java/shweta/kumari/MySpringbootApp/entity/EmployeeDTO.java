package shweta.kumari.MySpringbootApp.entity;


import jakarta.persistence.*;
@Entity
@Table(name="EMPLOYEEDTO")
public class EmployeeDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @Column(name="NAME")
    String name;

    @Column(name="SALARY")
    Double salary;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
       this. salary = salary;
    }
}
