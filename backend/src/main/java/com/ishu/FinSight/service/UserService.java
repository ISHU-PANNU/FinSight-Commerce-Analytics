package com.ishu.finsight.service;

import com.ishu.finsight.dto.RegisterRequest;
import com.ishu.finsight.entity.Role;
import com.ishu.finsight.entity.User;
import com.ishu.finsight.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.ishu.finsight.dto.ApiResponse;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ApiResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return new ApiResponse(false, "Email already exists");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());

        // BCrypt later
        user.setPassword(request.getPassword());

        user.setRole(Role.USER);

        userRepository.save(user);

        return new ApiResponse(true, "User registered successfully");
    }

}