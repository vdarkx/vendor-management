package com.vendor.service;

import com.vendor.dto.auth.AuthResponse;
import com.vendor.dto.auth.LoginRequest;

public interface AuthService {
    AuthResponse login(LoginRequest request);
}
