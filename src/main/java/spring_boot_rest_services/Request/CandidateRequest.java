package spring_boot_rest_services.Request;

import lombok.Data;

@Data
public class CandidateRequest {
    private String firstName;
    private String lastName;
    private String city;
    private int age;
    private String email;
}
