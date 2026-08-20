package spring_boot_rest_services.Service;

import org.springframework.stereotype.Service;
import spring_boot_rest_services.Entity.Admin;
import spring_boot_rest_services.Repository.AdminRepository;
import spring_boot_rest_services.Request.AdminRegister;
import org.springframework.beans.factory.annotation.Autowired;
import spring_boot_rest_services.Request.AdminRequest;
import spring_boot_rest_services.Request.AdminResponse;

@Service
public class AdminService {

    @Autowired
    AdminRepository repository;

    public String createNewAdmin(AdminRegister register){

        Admin admin = new Admin();
        admin.setAge(register.getAge());
        admin.setCity(register.getCity());
        admin.setEmail(register.getEmail());
        admin.setPassword(register.getPassword());
        admin.setUsername(register.getUsername());
        if(repository.findById(register.getEmail()).isEmpty()){
            repository.save(admin);
            return "admin created successfully";
        }

        return "email already existed";
    }

    public Admin adminSignIn(AdminRequest request) {
        Admin admin = repository.findByEmailAndPassword(request.getEmail(),request.getPassword());
        if(admin!=null){
            return admin;
        }
        return null;
    }
}
