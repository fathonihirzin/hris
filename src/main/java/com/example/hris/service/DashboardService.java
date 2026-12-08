package com.example.hris.service;

import com.example.hris.model.DTO.response.DashboardResponse;
import com.example.hris.model.response.DataResponse;
import org.springframework.http.ResponseEntity;

public interface DashboardService {
    ResponseEntity<DataResponse<DashboardResponse>> stats();
}