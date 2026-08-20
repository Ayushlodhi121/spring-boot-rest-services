package spring_boot_rest_services.Controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import spring_boot_rest_services.Entity.CandidateInfo;
import spring_boot_rest_services.Request.CandidateRequest;
import org.springframework.beans.factory.annotation.Autowired;

import spring_boot_rest_services.Request.CandidateResponse;
import spring_boot_rest_services.Service.CandidateService;

import java.util.List;

@RestController
@RequestMapping("/candidate")
public class CandidateController {

    @Autowired
    CandidateService service;

    @PostMapping("/createCandidate")
    public CandidateInfo createCandidate(@RequestBody CandidateRequest request){
        return service.createCandidate(request);
    }

    @GetMapping("/loadAllCandidates")
    public List<CandidateResponse> loadAllCandidates(@RequestParam("city") String city){
        return service.loadCandidateByCity(city);
    }

    @GetMapping("/loadCandidates")
    public List<CandidateResponse> loadCandidates(@RequestParam String city, @RequestParam String lastName){
        return service.loadCandidates(city,lastName);
    }
}
