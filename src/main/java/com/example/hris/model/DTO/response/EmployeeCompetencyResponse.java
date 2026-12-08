package com.example.hris.model.DTO.response;

import com.example.hris.model.entity.EmployeeCompetency;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class EmployeeCompetencyResponse {
    private Long id;
    private CompetencyResponse competency;
    private String grade;
    private String certificatePath;

    public static EmployeeCompetencyResponse from(EmployeeCompetency ec) {
        EmployeeCompetencyResponse r = new EmployeeCompetencyResponse();
        r.setId(ec.getId());
        r.setCompetency(CompetencyResponse.from(ec.getCompetency()));
        r.setGrade(ec.getGrade() != null ? ec.getGrade().name() : null);
        r.setCertificatePath(ec.getCertificatePath());
        return r;
    }
}