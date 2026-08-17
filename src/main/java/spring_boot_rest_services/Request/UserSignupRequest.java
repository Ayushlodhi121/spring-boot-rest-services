package spring_boot_rest_services.Request;

import lombok.Data;

@Data
public class UserSignupRequest {

    String firstName;
    String lastName;
    String city;
    String email;
    int age;
}
