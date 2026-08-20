package spring_boot_rest_services.Request;

import lombok.Data;

@Data
public class AdminRegister {

    private String email;
    private String username;
    private String password;
    private String city;
    private int age;
}
