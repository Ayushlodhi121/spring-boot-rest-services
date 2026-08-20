package spring_boot_rest_services.Controllers;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring_boot_rest_services.Request.AdminRegister;
import spring_boot_rest_services.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/admin")
public class AdminRegisterController {

    @Autowired
    AdminService service;

    @PostMapping(path = "/create", consumes = MediaType.APPLICATION_JSON_VALUE)
    public String createAdmin(@RequestBody AdminRegister register){

        String result = service.createNewAdmin(register);
        return result;
    }
}
