package com.example.hris.model.DTO.response;

import lombok.*;

import java.util.Map;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class DashboardResponse {
    private long totalEmployees;
    private Map<String, Long> employeesByPosition;
    private Map<String, Map<String, Long>> employeesByCompetency;
    private long newLastMonth;
    private long newLast3Months;
}