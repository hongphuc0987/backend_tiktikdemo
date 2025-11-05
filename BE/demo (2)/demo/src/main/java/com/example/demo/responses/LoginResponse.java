package com.example.demo.responses;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponse {
    private String refreshToken;

    private String accessToken;

    private Long userId;

    private String fullName;

    private String roleName;
}
