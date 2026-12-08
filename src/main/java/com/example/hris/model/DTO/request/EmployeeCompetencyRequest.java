package com.example.hris.model.DTO.request;

import com.example.hris.model.entity.EmployeeCompetency;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeCompetencyRequest {

    @NotNull
    private Long competencyId;

    @NotNull
    private EmployeeCompetency.Grade grade;
}
