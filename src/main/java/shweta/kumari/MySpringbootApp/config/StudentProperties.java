package shweta.kumari.MySpringbootApp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "student")
public class StudentProperties {
    String name;
    int id;
    String branch;

    public StudentProperties(String name, int id, String branch) {
        this.name = name;
        this.id = id;
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "StudentProperties{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", branch='" + branch + '\'' +
                '}';
    }
}
