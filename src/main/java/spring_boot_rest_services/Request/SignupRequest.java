package spring_boot_rest_services.Request;

import lombok.Data;

@Data
public class SignupRequest {

    private String firstName;
    private String emailId;
    private String lastName;
    private String city;
    private String contact;
    private int age;
}
