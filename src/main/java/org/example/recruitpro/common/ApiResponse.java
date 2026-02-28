package org.example.recruitpro.common;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {

    private String status;   // SUCCESS | ERROR
    private String message;  // Thông điệp tổng
    private T data;          // Payload (hoặc lỗi chi tiết)
}
