package com.example.hris.model.DTO.request;

import com.example.hris.model.entity.Employee;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
public class PatchEmployeeRequest {
    private String name;
    private Employee.Gender gender;
    private LocalDate joinDate;
    private String email;
    private String position;
    private List<EmployeeCompetencyRequest> competencies;
}