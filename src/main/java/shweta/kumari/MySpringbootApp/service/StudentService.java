package shweta.kumari.MySpringbootApp.service;

import org.springframework.stereotype.Service;
import shweta.kumari.MySpringbootApp.config.StudentProperties;

@Service
public class StudentService {
    private final StudentProperties studentProperties;

    public StudentService(StudentProperties studentProperties) {
        this.studentProperties = studentProperties;
    }

    public String getStudentDetails(){
        return studentProperties.toString();
    }
}
