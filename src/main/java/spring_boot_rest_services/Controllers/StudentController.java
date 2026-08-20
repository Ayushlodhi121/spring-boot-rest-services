package spring_boot_rest_services.Controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring_boot_rest_services.Request.Student;
import spring_boot_rest_services.Request.Subjects;

import java.util.List;


@RestController
@RequestMapping("/student")
public class StudentController {

    @PostMapping("/subjects")
    public String studentSubjects(@RequestBody List<Subjects> subjects){
        System.out.println(subjects);
        return "students subject";
    }

    @PostMapping("/createStudent")
    public String createStudent(@RequestBody Student student){
        System.out.println(student.getName());
        System.out.println(student.getSubjects());
        return "student created";
    }
}
