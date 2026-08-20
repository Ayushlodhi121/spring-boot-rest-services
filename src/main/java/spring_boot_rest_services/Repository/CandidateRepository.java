package spring_boot_rest_services.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot_rest_services.Entity.CandidateInfo;
import spring_boot_rest_services.Request.CandidateResponse;

import java.util.List;
import java.util.Optional;

public interface CandidateRepository extends JpaRepository<CandidateInfo, String> {
    List<CandidateInfo> findByCityAndLastName(String city, String lastName);
    List<CandidateInfo> findByCity(String city);
}
