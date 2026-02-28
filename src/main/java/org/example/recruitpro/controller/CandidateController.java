package org.example.recruitpro.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.recruitpro.common.ApiResponse;
import org.example.recruitpro.dto.request.CandidateCreateRequest;
import org.example.recruitpro.dto.request.CandidateUpdateDTO;
import org.example.recruitpro.dto.response.CandidateResponse;
import org.example.recruitpro.service.CandidateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;

    @PostMapping
    public CandidateResponse create(@Valid @RequestBody CandidateCreateRequest request) {
        return candidateService.createCandidate(request);
    }
    @PutMapping("/api/candidates/update/{id}")
    public ApiResponse<CandidateResponse> updateCandidate(
            @PathVariable Long id,
            @Valid @ModelAttribute CandidateUpdateDTO request) {

        CandidateResponse response = candidateService.updateCandidate(id, request);

        return ApiResponse.<CandidateResponse>builder()
                .status("SUCCESS")
                .message("Candidate updated successfully")
                .data(response)
                .build();
    }
}
