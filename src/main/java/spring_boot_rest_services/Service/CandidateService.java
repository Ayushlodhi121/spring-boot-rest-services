package spring_boot_rest_services.Service;

import org.springframework.stereotype.Service;
import spring_boot_rest_services.Entity.CandidateInfo;
import spring_boot_rest_services.Repository.CandidateRepository;
import spring_boot_rest_services.Request.CandidateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import spring_boot_rest_services.Request.CandidateResponse;

import java.util.List;
import java.util.Optional;


@Service
public class CandidateService {

    @Autowired
    CandidateRepository repository;

    public CandidateInfo createCandidate(CandidateRequest request) {
        CandidateInfo candidate = new CandidateInfo();
        candidate.setAge(request.getAge());
        candidate.setCity(request.getCity());
        candidate.setEmail(request.getEmail());
        candidate.setFirstName(request.getFirstName());
        candidate.setLastName(request.getLastName());

        return repository.save(candidate);
    }

    public List<CandidateResponse> loadCandidateByCity(String city) {
        List<CandidateInfo> list = repository.findByCity(city);
        List<CandidateResponse> res = list.stream()
                .map(candidate -> new CandidateResponse(
                        candidate.getEmail(),
                        candidate.getFirstName(),
                        candidate.getLastName(),
                        candidate.getCity(),
                        candidate.getAge()
                ))
                .toList();
        return res;
    }

    public List<CandidateResponse> loadCandidates(String city, String lastname) {
        List<CandidateInfo> can = repository.findByCityAndLastName(city,lastname);
        List<CandidateResponse> res = can.stream().map(
                candidate -> new CandidateResponse(
                        candidate.getEmail(),
                        candidate.getFirstName(),
                        candidate.getLastName(),
                        candidate.getCity(),
                        candidate.getAge()
                )).toList();
        return res;
    }
}
