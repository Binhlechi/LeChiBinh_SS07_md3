package org.example.recruitpro.service;

import org.example.recruitpro.dto.request.CandidateCreateRequest;
import org.example.recruitpro.dto.request.CandidateUpdateDTO;
import org.example.recruitpro.dto.response.CandidateResponse;

public interface CandidateService {

    CandidateResponse createCandidate(CandidateCreateRequest request);
    CandidateResponse updateCandidate(Long id, CandidateUpdateDTO request);
}
