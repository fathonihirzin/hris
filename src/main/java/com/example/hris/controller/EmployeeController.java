package com.example.hris.controller;

import com.example.hris.model.DTO.request.EmployeeRequest;
import com.example.hris.model.DTO.request.PatchEmployeeRequest;
import com.example.hris.model.DTO.response.EmployeeResponse;
import com.example.hris.model.response.AllDataResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.model.response.DefaultResponse;
import com.example.hris.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @GetMapping
    public ResponseEntity<AllDataResponse<EmployeeResponse>> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataResponse<EmployeeResponse>> get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DataResponse<EmployeeResponse>> create(
            @Valid @RequestPart("employee") EmployeeRequest req,
            MultipartHttpServletRequest request) throws IOException {
        return service.create(req, extractFiles(request));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DataResponse<EmployeeResponse>> update(
            @PathVariable Long id,
            @Valid @RequestPart("employee") EmployeeRequest req,
            MultipartHttpServletRequest request) throws IOException {
        return service.update(id, req, extractFiles(request));
    }

    @PatchMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DataResponse<EmployeeResponse>> patch(
            @PathVariable Long id,
            @Valid @RequestPart("employee") PatchEmployeeRequest req,
            MultipartHttpServletRequest request) throws IOException {
        return service.patch(id, req, extractFiles(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DefaultResponse> delete(@PathVariable Long id) {
        return service.delete(id);
    }

    private Map<String, MultipartFile> extractFiles(MultipartHttpServletRequest request) {
        Map<String, MultipartFile> result = new HashMap<>();
        request.getFileMap().forEach((key, file) -> {
            if (key.startsWith("cert_")) {
                result.put(key.substring("cert_".length()), file);
            }
        });
        return result;
    }
}