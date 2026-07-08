package ra.demo.user_register.service;

import org.springframework.stereotype.Service;
import ra.demo.user_register.model.dto.CandidateCreateDTO;
import ra.demo.user_register.model.entity.Candidate;
@Service
public interface CandidateService {
    Candidate create(CandidateCreateDTO dto);
}
