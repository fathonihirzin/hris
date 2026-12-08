package com.example.hris.service;

import com.example.hris.model.DTO.request.LoginRequest;
import com.example.hris.model.DTO.request.RegisterRequest;
import com.example.hris.model.DTO.response.LoginResponse;
import com.example.hris.model.response.DataResponse;
import org.springframework.http.ResponseEntity;

public interface AuthService {
    ResponseEntity<DataResponse<LoginResponse>> login(LoginRequest req);
    ResponseEntity<DataResponse<LoginResponse>> register(RegisterRequest req);
}