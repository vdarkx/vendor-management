package com.vendor.service.impl;

import com.vendor.dto.user.UserCreateRequest;
import com.vendor.dto.user.UserResponse;
import com.vendor.entity.User;
import com.vendor.exception.BusinessLogicException;
import com.vendor.mapper.EntityDtoMapper;
import com.vendor.repository.UserRepository;
import com.vendor.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EntityDtoMapper mapper;

    @Override
    public UserResponse createUser(UserCreateRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BusinessLogicException("User already exists with this email");
        }
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .department(request.getDepartment())
                .build();
        return mapper.toUserResponse(userRepository.save(user));
    }
}
