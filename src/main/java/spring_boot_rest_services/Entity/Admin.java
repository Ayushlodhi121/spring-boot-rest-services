package spring_boot_rest_services.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="admin")
public class Admin {
    @Id
    private String email;
    private String username;
    private String city;
    private String password;
    private int age;
}
