package com.example.hris.controller;

import com.example.hris.model.DTO.request.LoginRequest;
import com.example.hris.model.DTO.request.RegisterRequest;
import com.example.hris.model.DTO.response.LoginResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/login")
    public ResponseEntity<DataResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }

    @PostMapping("/register")
    public ResponseEntity<DataResponse<LoginResponse>> register(@Valid @RequestBody RegisterRequest req) {
        return service.register(req);
    }
}