package spring_boot_rest_services.Request;

import lombok.Data;

import java.util.List;

@Data
public class Student {

    private String name;
    private List<Subjects> subjects;
}
