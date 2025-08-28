package com.example.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class AuthDtos {
    @Data
    public static class LoginRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
    }

    @Data
    public static class RegisterRequest {
        @NotBlank
        @Size(min = 3, max = 50)
        private String username;
        @NotBlank
        @Size(min = 6, max = 100)
        private String password;
        @NotBlank
        private String fullName;
        private Set<String> roles; // ADMIN, MANAGER, STAFF
    }

    @Data
    public static class AuthResponse {
        private String token;
        private String username;
    }
}


