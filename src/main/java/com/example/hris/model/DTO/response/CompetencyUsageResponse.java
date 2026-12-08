package com.example.hris.model.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompetencyUsageResponse {
    private Long competencyId;
    private String competencyName;
    private long usageCount;
    private List<String> employees;
}
