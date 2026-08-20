package spring_boot_rest_services.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import spring_boot_rest_services.Request.SignupRequest;

@Service
public class SignupService {
    public String createUser(@RequestBody SignupRequest request) {
        return "User Created!!!";
    }
}
