package com.vendor.dto.auth;

import com.vendor.entity.enums.Role;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AuthResponse {
    private String token;
    private Long userId;
    private String email;
    private Role role;
}
