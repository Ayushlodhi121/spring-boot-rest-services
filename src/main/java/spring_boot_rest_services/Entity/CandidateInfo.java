package spring_boot_rest_services.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CandidateInfo {
    @Id
    private String email;
    private String firstName;
    private String lastName;
    private String city;
    private int age;

}
