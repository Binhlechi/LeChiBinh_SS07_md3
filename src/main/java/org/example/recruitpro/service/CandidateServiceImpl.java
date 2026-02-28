package org.example.recruitpro.service;

import lombok.RequiredArgsConstructor;
import org.example.recruitpro.dto.request.CandidateCreateRequest;
import org.example.recruitpro.dto.request.CandidateUpdateDTO;
import org.example.recruitpro.dto.response.CandidateResponse;
import org.example.recruitpro.entity.Candidate;
import org.example.recruitpro.repository.CandidateRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    @Override
    public CandidateResponse createCandidate(CandidateCreateRequest request) {

        if (candidateRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Candidate candidate = Candidate.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .age(request.getAge())
                .yearsOfExperience(request.getYearsOfExperience())
                .phone(request.getPhone())   // thêm ở đây
                .build();

        Candidate saved = candidateRepository.save(candidate);

        return CandidateResponse.builder()
                .id(saved.getId())
                .fullName(saved.getFullName())
                .email(saved.getEmail())
                .age(saved.getAge())
                .yearsOfExperience(saved.getYearsOfExperience())
                .build();
    }
    @Override
    public CandidateResponse updateCandidate(Long id, CandidateUpdateDTO request) {

        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        candidate.setAddress(request.getAddress());
        candidate.setBio(request.getBio());

        candidateRepository.save(candidate);

        return mapToResponse(candidate);
    }
    private CandidateResponse mapToResponse(Candidate candidate) {
        return CandidateResponse.builder()
                .id(candidate.getId())
                .address(candidate.getAddress())
                .bio(candidate.getBio())
                // thêm các field khác nếu có
                .build();
    }
}
