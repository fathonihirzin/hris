package com.example.hris.service;

import com.example.hris.model.DTO.request.EmployeeRequest;
import com.example.hris.model.DTO.request.PatchEmployeeRequest;
import com.example.hris.model.DTO.response.EmployeeResponse;
import com.example.hris.model.response.AllDataResponse;
import com.example.hris.model.response.DataResponse;
import com.example.hris.model.response.DefaultResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

public interface EmployeeService {
    ResponseEntity<DataResponse<EmployeeResponse>> create(EmployeeRequest req, Map<String, MultipartFile> files) throws IOException;
    ResponseEntity<DataResponse<EmployeeResponse>> update(Long id, EmployeeRequest req, Map<String, MultipartFile> files) throws IOException;
    ResponseEntity<DataResponse<EmployeeResponse>> patch(Long id, PatchEmployeeRequest req, Map<String, MultipartFile> files) throws IOException;
    ResponseEntity<AllDataResponse<EmployeeResponse>> list();
    ResponseEntity<DataResponse<EmployeeResponse>> findById(Long id);
    ResponseEntity<DefaultResponse> delete(Long id);
}