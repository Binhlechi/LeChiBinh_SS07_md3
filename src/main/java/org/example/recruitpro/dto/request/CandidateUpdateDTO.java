package org.example.recruitpro.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateUpdateDTO {

    @NotBlank(message = "Address must not be blank")
    private String address;

    @Size(max = 200, message = "Bio must not exceed 200 characters")
    private String bio;
}
