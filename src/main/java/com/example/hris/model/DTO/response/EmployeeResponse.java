package com.example.hris.model.DTO.response;

import com.example.hris.model.entity.Employee;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class EmployeeResponse {
    private Long id;
    private String name;
    private String gender;
    private LocalDate joinDate;
    private String email;
    private String position;
    private LocalDateTime createdAt;
    private List<EmployeeCompetencyResponse> competencies;

    public static EmployeeResponse from(Employee e) {
        EmployeeResponse r = new EmployeeResponse();
        r.setId(e.getId());
        r.setName(e.getName());
        r.setGender(e.getGender() != null ? e.getGender().name() : null);
        r.setJoinDate(e.getJoinDate());
        r.setEmail(e.getEmail());
        r.setPosition(e.getPosition());
        r.setCreatedAt(e.getCreatedAt());
        r.setCompetencies(
                e.getCompetencies() == null
                        ? List.of()
                        : e.getCompetencies().stream()
                        .map(EmployeeCompetencyResponse::from)
                        .toList()
        );
        return r;
    }
}