package com.user_authentication.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.user_authentication.DTO.LoginRequest;
import com.user_authentication.DTO.UpdateUserRequest;
import com.user_authentication.DTO.UserRegistrationRequest;
import com.user_authentication.DTO.UserResponse;
import com.user_authentication.repository.UserRepository;
import com.user_authentication.security.JwtUtil;
import com.user_authentication.service.UserService;
import com.user_authentication.user.User;


@Service
public class UserAuthenticationImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {
        if(userRepository.findByEmail(request.getEmail()).isPresent())
            throw new RuntimeException("Email already registered");
        if(userRepository.findByPhone(request.getPhone()).isPresent())
            throw new RuntimeException("Phone already registered");

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setVerified(false);
        user.setMfaEnabled(false);

        userRepository.save(user);
        return toUserResponse(user);
    }

    @Override
    public String login(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getUsername());
        if (userOpt.isEmpty()) {
            userOpt = userRepository.findByPhone(request.getUsername());
        }

        User user = userOpt.orElseThrow(() -> new RuntimeException("User not found"));
        
        

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getEmail());
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return toUserResponse(user);
    }

    @Override
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        if(request.getPassword() != null && !request.getPassword().isBlank())
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        if(request.getMfaEnabled() != null)
            user.setMfaEnabled(request.getMfaEnabled());

        userRepository.save(user);
        return toUserResponse(user);
    }

    private UserResponse toUserResponse(User user) {
        UserResponse resp = new UserResponse();
        resp.setId(user.getId());
        resp.setFullName(user.getFullName());
        resp.setEmail(user.getEmail());
        resp.setPhone(user.getPhone());
        resp.setVerified(user.isVerified());
        resp.setMfaEnabled(user.isMfaEnabled());
        return resp;
    }
}
