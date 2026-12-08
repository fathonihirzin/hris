package com.example.hris.service.impl;

import com.example.hris.exception.custom.InvalidRequestException;
import com.example.hris.model.DTO.request.LoginRequest;
import com.example.hris.model.DTO.request.RegisterRequest;
import com.example.hris.model.DTO.response.LoginResponse;
import com.example.hris.model.entity.User;
import com.example.hris.model.response.DataResponse;
import com.example.hris.model.response.Responses;
import com.example.hris.repository.UserRepository;
import com.example.hris.security.JwtUtil;
import com.example.hris.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<DataResponse<LoginResponse>> login(LoginRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new InvalidRequestException("Invalid email or password"));

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new InvalidRequestException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return Responses.fetched(new LoginResponse(token, user.getName(), user.getEmail()));
    }

    @Override
    @Transactional
    public ResponseEntity<DataResponse<LoginResponse>> register(RegisterRequest req) {
        if (userRepo.existsByEmail(req.getEmail())) {
            throw new InvalidRequestException("Email is already registered");
        }

        User user = new User();
        user.setEmail(req.getEmail());
        user.setName(req.getName());
        user.setPassword(encoder.encode(req.getPassword()));
        userRepo.save(user);

        String token = jwtUtil.generateToken(user.getEmail());
        return Responses.created(new LoginResponse(token, user.getName(), user.getEmail()));
    }
}