package org.example.recruitpro.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class CandidateCreateRequest {

    @NotBlank
    @Size(min = 5, max = 50)
    private String fullName;

    @NotBlank
    @Email
    private String email;

    @NotNull
    @Min(18)
    private Integer age;

    @NotNull
    @Min(0)
    private Integer yearsOfExperience;
    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(
            regexp = "^(03|05|07|08|09)[0-9]{8}$",
            message = "Số điện thoại không hợp lệ"
    )
    private String phone;
}