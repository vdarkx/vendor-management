package com.vendor.dto.user;

import com.vendor.entity.enums.Role;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private String department;
    private LocalDateTime createdAt;
}
