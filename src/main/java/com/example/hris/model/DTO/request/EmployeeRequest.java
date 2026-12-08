package com.example.hris.model.DTO.request;

import com.example.hris.model.entity.Employee;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
public class EmployeeRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Gender is required")
    private Employee.Gender gender;

    @NotNull(message = "Join date is required")
    private LocalDate joinDate;

    @NotBlank(message = "Email is required")
    @Email(message = "Email format is invalid")
    private String email;

    @NotBlank(message = "Position is required")
    private String position;

    private List<EmployeeCompetencyRequest> competencies;
}