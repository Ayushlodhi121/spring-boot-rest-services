package spring_boot_rest_services.Controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring_boot_rest_services.Entity.Admin;
import spring_boot_rest_services.Request.AdminRequest;
import spring_boot_rest_services.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/admin")
public class AdminSigninController {

    @Autowired
    AdminService adminService;
    @PostMapping("/signin")
    public Admin adminSignIn(@RequestBody AdminRequest request){

        Admin admin = adminService.adminSignIn(request);
        return admin;
    }


}
