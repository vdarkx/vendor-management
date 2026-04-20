package com.vendor.service;

import com.vendor.dto.user.UserCreateRequest;
import com.vendor.dto.user.UserResponse;

public interface UserService {
    UserResponse createUser(UserCreateRequest request);
}
