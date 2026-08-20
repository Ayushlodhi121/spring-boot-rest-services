package spring_boot_rest_services.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class CandidateResponse {
    String email;
    String firstName;
    String lastName;
    String city;
    int age;
}
