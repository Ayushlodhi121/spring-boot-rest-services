package spring_boot_rest_services.Controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring_boot_rest_services.Request.UserSignupRequest;

@RestController
@RequestMapping("/user")
public class UserSignupController {

        @PostMapping("/signUp")
        public String userSignUp(@RequestBody UserSignupRequest request){
            System.out.println(request);
            return "Registration successfully";
        }
}
