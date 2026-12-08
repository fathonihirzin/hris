package com.example.hris.controller;

import com.example.hris.model.DTO.request.CompetencyRequest;
import com.example.hris.model.DTO.request.PatchCompetencyRequest;
import com.example.hris.model.DTO.response.CompetencyResponse;
import com.example.hris.model.DTO.response.CompetencyUsageResponse;
import com.example.hris.model.response.AllDataResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.model.response.DefaultResponse;
import com.example.hris.service.CompetencyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/competencies")
@RequiredArgsConstructor
public class CompetencyController {

    private final CompetencyService service;

    @GetMapping
    public ResponseEntity<AllDataResponse<CompetencyResponse>> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataResponse<CompetencyResponse>> get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/usage")
    public ResponseEntity<DataResponse<CompetencyUsageResponse>> usage(@PathVariable Long id) {
        return service.getUsage(id);
    }

    @PostMapping
    public ResponseEntity<DataResponse<CompetencyResponse>> create(
            @Valid @RequestBody CompetencyRequest req) {
        return service.create(req);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DataResponse<CompetencyResponse>> update(
            @PathVariable Long id, @Valid @RequestBody CompetencyRequest req) {
        return service.update(id, req);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DataResponse<CompetencyResponse>> patch(
            @PathVariable Long id, @Valid @RequestBody PatchCompetencyRequest req) {
        return service.patch(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DefaultResponse> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}