package spring_boot_rest_services.Controllers;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import spring_boot_rest_services.Request.SignupRequest;
import spring_boot_rest_services.Service.SignupService;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/user")
public class SignupController {

    @Autowired
    SignupService service;

    @PostMapping("/createUser")
    public String createUser(@Valid @RequestBody SignupRequest request) {
        System.out.println("New user: " + request);
        return service.createUser(request);
    }
}
