package com.example.hris.service.impl;

import com.example.hris.model.DTO.response.DashboardResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.model.response.Responses;
import com.example.hris.repository.EmployeeRepository;
import com.example.hris.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final EmployeeRepository employeeRepo;

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<DataResponse<DashboardResponse>> stats() {
        Map<String, Long> byPosition = employeeRepo.countByPosition().stream()
                .collect(Collectors.toMap(
                        r -> (String) r[0],
                        r -> (Long) r[1],
                        (a, b) -> a,
                        LinkedHashMap::new
                ));

        Map<String, Map<String, Long>> byCompetencyAndGrade = new LinkedHashMap<>();
        for (Object[] row : employeeRepo.countByCompetencyAndGrade()) {
            String name = (String) row[0];
            String grade = String.valueOf(row[1]);
            Long count = (Long) row[2];
            byCompetencyAndGrade
                    .computeIfAbsent(name, k -> new LinkedHashMap<>())
                    .put(grade, count);
        }

        LocalDate today = LocalDate.now(ZoneId.systemDefault());
        LocalDate twoMonthsAgo = today.minusMonths(2);
        LocalDate threeMonthsAgo = today.minusMonths(3);

        long bucket1 = employeeRepo.countByJoinDateAfter(twoMonthsAgo);
        long bucket2 = employeeRepo.countByJoinDateBetween(threeMonthsAgo, twoMonthsAgo);

        DashboardResponse data = new DashboardResponse();
        data.setTotalEmployees(employeeRepo.count());
        data.setEmployeesByPosition(byPosition);
        data.setEmployeesByCompetency(byCompetencyAndGrade);
        data.setNewLastMonth(bucket1);
        data.setNewLast3Months(bucket2);

        return Responses.fetched(data);
    }
}