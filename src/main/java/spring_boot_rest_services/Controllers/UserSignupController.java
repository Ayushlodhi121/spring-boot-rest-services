package spring_boot_rest_services.Controllers;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import spring_boot_rest_services.Request.UserSignupRequest;

@RestController
@RequestMapping("/user")
public class UserSignupController {

//        @PostMapping(path = "/signUp", produces = MediaType.APPLICATION_JSON_VALUE)
//        public String userSignUp(@RequestBody UserSignupRequest request){
//            System.out.println(request);
//            return "Registration successfully";
//        }
//
//        @GetMapping(path = "/get/user", consumes = MediaType.APPLICATION_JSON_VALUE)
//        public UserSignupRequest getUser(){
//            UserSignupRequest request = new UserSignupRequest();
//            request.setAge(12);
//            request.setCity("Bhopal");
//            request.setEmail("rohan@gmail.com");
//            request.setFirstName("Rohan");
//            request.setLastName("Lodhi");
//            return request;
//        }
}
