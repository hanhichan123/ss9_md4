package com.ra.service;

import com.ra.dto.deparment.request.DepartmentRequestDTO;
import com.ra.dto.deparment.response.DepartmentResponseDTO;

import java.util.List;

public interface DepartmentService {
    List<DepartmentResponseDTO> findAll();
    DepartmentResponseDTO findById(Long id);
    DepartmentResponseDTO create(DepartmentRequestDTO  departmentRequestDTO);
}
