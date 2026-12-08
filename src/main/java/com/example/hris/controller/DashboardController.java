package com.example.hris.controller;

import com.example.hris.model.DTO.response.DashboardResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping
    public ResponseEntity<DataResponse<DashboardResponse>> stats() {
        return service.stats();
    }
}