package spring_boot_rest_services.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot_rest_services.Entity.Admin;

public interface AdminRepository extends JpaRepository<Admin,String> {
    Admin findByEmailAndPassword(String email, String password);
}
