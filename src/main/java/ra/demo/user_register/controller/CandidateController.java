package ra.demo.user_register.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ra.demo.user_register.model.dto.CandidateCreateDTO;
import ra.demo.user_register.model.entity.Candidate;
import ra.demo.user_register.service.CandidateService;

@RestController
@RequestMapping("/api/v1/candidate")
public class CandidateController {

    @Autowired
    private CandidateService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Candidate createCandidate(
            @Valid @RequestBody CandidateCreateDTO dto) {
        return service.create(dto);
    }
}
