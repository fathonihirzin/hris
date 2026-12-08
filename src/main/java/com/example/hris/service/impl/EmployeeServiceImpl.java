package com.example.hris.service.impl;

import com.example.hris.exception.custom.InvalidRequestException;
import com.example.hris.exception.custom.ResourceNotFoundException;
import com.example.hris.model.DTO.request.EmployeeCompetencyRequest;
import com.example.hris.model.DTO.request.EmployeeRequest;
import com.example.hris.model.DTO.request.PatchEmployeeRequest;
import com.example.hris.model.DTO.response.EmployeeResponse;
import com.example.hris.model.entity.Competency;
import com.example.hris.model.entity.Employee;
import com.example.hris.model.entity.EmployeeCompetency;
import com.example.hris.model.response.AllDataResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.model.response.DefaultResponse;
import com.example.hris.model.response.Responses;
import com.example.hris.repository.CompetencyRepository;
import com.example.hris.repository.EmployeeRepository;
import com.example.hris.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepo;
    private final CompetencyRepository competencyRepo;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    @Transactional
    public ResponseEntity<DataResponse<EmployeeResponse>> create(
            EmployeeRequest req, Map<String, MultipartFile> files) throws IOException {

        if (employeeRepo.existsByEmail(req.getEmail())) {
            throw new InvalidRequestException("Email already used by another employee");
        }

        Employee emp = new Employee();
        emp.setName(req.getName());
        emp.setGender(req.getGender());
        emp.setJoinDate(req.getJoinDate());
        emp.setEmail(req.getEmail());
        emp.setPosition(req.getPosition());
        emp.setCreatedAt(LocalDateTime.now(ZoneId.systemDefault()));

        applyCompetencies(emp, req.getCompetencies(), files);
        return Responses.created(EmployeeResponse.from(employeeRepo.save(emp)));
    }

    @Override
    @Transactional
    public ResponseEntity<DataResponse<EmployeeResponse>> update(
            Long id, EmployeeRequest req, Map<String, MultipartFile> files) throws IOException {

        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (!emp.getEmail().equals(req.getEmail()) && employeeRepo.existsByEmail(req.getEmail())) {
            throw new InvalidRequestException("Email already used by another employee");
        }

        emp.setName(req.getName());
        emp.setGender(req.getGender());
        emp.setJoinDate(req.getJoinDate());
        emp.setEmail(req.getEmail());
        emp.setPosition(req.getPosition());

        applyCompetencies(emp, req.getCompetencies(), files);
        return Responses.updated(EmployeeResponse.from(employeeRepo.save(emp)));
    }

    @Override
    @Transactional
    public ResponseEntity<DataResponse<EmployeeResponse>> patch(
            Long id, PatchEmployeeRequest req, Map<String, MultipartFile> files) throws IOException {

        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (req.getName() != null) emp.setName(req.getName());
        if (req.getGender() != null) emp.setGender(req.getGender());
        if (req.getJoinDate() != null) emp.setJoinDate(req.getJoinDate());
        if (req.getPosition() != null) emp.setPosition(req.getPosition());
        if (req.getEmail() != null) {
            if (!emp.getEmail().equals(req.getEmail()) && employeeRepo.existsByEmail(req.getEmail())) {
                throw new InvalidRequestException("Email already used by another employee");
            }
            emp.setEmail(req.getEmail());
        }

        if (req.getCompetencies() != null) {
            applyCompetencies(emp, req.getCompetencies(), files);
        } else if (!files.isEmpty()) {
            for (EmployeeCompetency ec : emp.getCompetencies()) {
                MultipartFile f = files.get(ec.getCompetency().getId().toString());
                if (f != null && !f.isEmpty()) {
                    ec.setCertificatePath(storeFile(f));
                }
            }
        }

        return Responses.updated(EmployeeResponse.from(employeeRepo.save(emp)));
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<AllDataResponse<EmployeeResponse>> list() {
        List<EmployeeResponse> data = employeeRepo.findAll().stream()
                .map(EmployeeResponse::from)
                .toList();
        return Responses.fetchedList(data);
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<DataResponse<EmployeeResponse>> findById(Long id) {
        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        return Responses.fetched(EmployeeResponse.from(emp));
    }

    @Override
    @Transactional
    public ResponseEntity<DefaultResponse> delete(Long id) {
        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        employeeRepo.delete(emp);
        return Responses.deleted();
    }

    private void applyCompetencies(Employee emp, List<EmployeeCompetencyRequest> compReqs,
                                   Map<String, MultipartFile> files) throws IOException {
        if (compReqs == null) return;
        if (emp.getCompetencies() == null) {
            emp.setCompetencies(new ArrayList<>());
        }

        Set<Long> newIds = compReqs.stream()
                .map(EmployeeCompetencyRequest::getCompetencyId)
                .collect(Collectors.toSet());

        emp.getCompetencies().removeIf(ec -> !newIds.contains(ec.getCompetency().getId()));

        for (EmployeeCompetencyRequest cr : compReqs) {
            Long cid = cr.getCompetencyId();

            EmployeeCompetency existing = emp.getCompetencies().stream()
                    .filter(ec -> ec.getCompetency().getId().equals(cid))
                    .findFirst()
                    .orElse(null);

            if (existing == null) {
                Competency competency = competencyRepo.findById(cid)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Competency not found: " + cid));
                existing = new EmployeeCompetency();
                existing.setEmployee(emp);
                existing.setCompetency(competency);
                emp.getCompetencies().add(existing);
            }

            existing.setGrade(cr.getGrade());

            MultipartFile file = files.get(cid.toString());
            if (file != null && !file.isEmpty()) {
                existing.setCertificatePath(storeFile(file));
            }
        }
    }

    private String storeFile(MultipartFile file) throws IOException {
        Path dir = Paths.get(uploadDir).toAbsolutePath();
        Files.createDirectories(dir);

        String original = file.getOriginalFilename() == null ? "file" : file.getOriginalFilename();
        String safe = original.replaceAll("[^a-zA-Z0-9._-]", "_");
        String filename = UUID.randomUUID() + "_" + safe;

        Files.copy(file.getInputStream(), dir.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
        return "/uploads/" + filename;
    }
}