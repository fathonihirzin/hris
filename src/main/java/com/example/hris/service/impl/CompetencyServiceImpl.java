package com.example.hris.service.impl;

import com.example.hris.exception.custom.ResourceNotFoundException;
import com.example.hris.model.DTO.request.CompetencyRequest;
import com.example.hris.model.DTO.request.PatchCompetencyRequest;
import com.example.hris.model.DTO.response.CompetencyResponse;
import com.example.hris.model.DTO.response.CompetencyUsageResponse;
import com.example.hris.model.entity.Competency;
import com.example.hris.model.entity.EmployeeCompetency;
import com.example.hris.model.response.AllDataResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.model.response.DefaultResponse;
import com.example.hris.model.response.Responses;
import com.example.hris.repository.CompetencyRepository;
import com.example.hris.repository.EmployeeCompetencyRepository;
import com.example.hris.service.CompetencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompetencyServiceImpl implements CompetencyService {

    private final CompetencyRepository repo;
    private final EmployeeCompetencyRepository employeeCompetencyRepo;

    @Override
    @Transactional
    public ResponseEntity<DataResponse<CompetencyResponse>> create(CompetencyRequest req) {
        Competency c = new Competency();
        c.setName(req.getName());
        return Responses.created(CompetencyResponse.from(repo.save(c)));
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<AllDataResponse<CompetencyResponse>> list() {
        List<CompetencyResponse> data = repo.findAll().stream()
                .map(CompetencyResponse::from)
                .toList();
        return Responses.fetchedList(data);
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<DataResponse<CompetencyResponse>> findById(Long id) {
        Competency c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competency not found"));
        return Responses.fetched(CompetencyResponse.from(c));
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<DataResponse<CompetencyUsageResponse>> getUsage(Long id) {
        Competency c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competency not found"));

        List<EmployeeCompetency> relations =
                employeeCompetencyRepo.findByCompetencyIdWithEmployee(id);

        CompetencyUsageResponse data = new CompetencyUsageResponse();
        data.setCompetencyId(c.getId());
        data.setCompetencyName(c.getName());
        data.setUsageCount(relations.size());
        data.setEmployees(relations.stream()
                .map(ec -> ec.getEmployee().getName())
                .toList());

        return Responses.fetched(data);
    }

    @Override
    @Transactional
    public ResponseEntity<DataResponse<CompetencyResponse>> update(Long id, CompetencyRequest req) {
        Competency c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competency not found"));
        c.setName(req.getName());
        return Responses.updated(CompetencyResponse.from(repo.save(c)));
    }

    @Override
    @Transactional
    public ResponseEntity<DataResponse<CompetencyResponse>> patch(Long id, PatchCompetencyRequest req) {
        Competency c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competency not found"));
        if (req.getName() != null) c.setName(req.getName());
        return Responses.updated(CompetencyResponse.from(repo.save(c)));
    }

    @Override
    @Transactional
    public ResponseEntity<DefaultResponse> delete(Long id) {
        Competency c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competency not found"));

        repo.delete(c);

        return Responses.deleted();
    }
}