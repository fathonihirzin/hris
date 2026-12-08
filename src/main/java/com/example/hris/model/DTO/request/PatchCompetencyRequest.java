package com.example.hris.model.DTO.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PatchCompetencyRequest {
    @NotBlank(message = "Competency name is required")
    private String name;
}