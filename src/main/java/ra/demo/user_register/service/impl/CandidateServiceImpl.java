package ra.demo.user_register.service.impl;

import org.springframework.stereotype.Service;
import ra.demo.user_register.model.dto.CandidateCreateDTO;
import ra.demo.user_register.model.entity.Candidate;
import ra.demo.user_register.repository.CandidateRepository;
import ra.demo.user_register.service.CandidateService;

@Service
public class CandidateServiceImpl implements CandidateService {
    private CandidateRepository repository;

    public CandidateServiceImpl(CandidateRepository repository) {
        this.repository = repository ;
    }

    @Override
    public Candidate create(CandidateCreateDTO dto) {
        Candidate candidate = new Candidate();
        candidate.setFullName(dto.getFullName());
        candidate.setEmail(dto.getEmail());
        candidate.setAge(dto.getAge());
        candidate.setYearsOfExperience(dto.getYearsOfExperience());

        return repository.save(candidate);
    }
}
