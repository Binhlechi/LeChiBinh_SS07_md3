package org.example.recruitpro.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@Data
@AllArgsConstructor
public class CandidateResponse {

    private Long id;
    private String fullName;
    private String email;
    private Integer age;
    private String address;
    private String bio;
    private Integer yearsOfExperience;
}
