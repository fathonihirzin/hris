package com.example.hris.service;

import com.example.hris.model.DTO.request.CompetencyRequest;
import com.example.hris.model.DTO.request.PatchCompetencyRequest;
import com.example.hris.model.DTO.response.CompetencyResponse;
import com.example.hris.model.DTO.response.CompetencyUsageResponse;
import com.example.hris.model.response.AllDataResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.model.response.DefaultResponse;
import org.springframework.http.ResponseEntity;

public interface CompetencyService {
    ResponseEntity<DataResponse<CompetencyResponse>> create(CompetencyRequest req);
    ResponseEntity<AllDataResponse<CompetencyResponse>> list();
    ResponseEntity<DataResponse<CompetencyResponse>> findById(Long id);
    ResponseEntity<DataResponse<CompetencyUsageResponse>> getUsage(Long id);
    ResponseEntity<DataResponse<CompetencyResponse>> update(Long id, CompetencyRequest req);
    ResponseEntity<DataResponse<CompetencyResponse>> patch(Long id, PatchCompetencyRequest req);
    ResponseEntity<DefaultResponse> delete(Long id);
}