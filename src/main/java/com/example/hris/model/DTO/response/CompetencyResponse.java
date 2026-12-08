package com.example.hris.model.DTO.response;

import com.example.hris.model.entity.Competency;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CompetencyResponse {
    private Long id;
    private String name;
    private String grade;

    public static CompetencyResponse from(Competency c) {
        if (c == null) return null;
        CompetencyResponse r = new CompetencyResponse();
        r.setId(c.getId());
        r.setName(c.getName());
        return r;
    }
}