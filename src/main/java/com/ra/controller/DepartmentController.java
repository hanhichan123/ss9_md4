package com.ra.controller;

import com.ra.dto.deparment.ResponseWrapper;
import com.ra.dto.deparment.request.DepartmentRequestDTO;
import com.ra.dto.deparment.response.DepartmentResponseDTO;
import com.ra.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;
    @GetMapping
    public ResponseEntity<?> getAll() {
        List<DepartmentResponseDTO> departmentResponseDTOList = departmentService.findAll();
        return ResponseEntity.status(200).body(ResponseWrapper.success(departmentResponseDTOList,"Danh sách phòng ban",HttpStatus.OK.value()));

    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getDepartmentById(@PathVariable Long id) {
        DepartmentResponseDTO department =  departmentService.findById(id);
        return ResponseEntity.status(200).body(ResponseWrapper.success(department,"Lấy về bản ghi thành công",HttpStatus.OK.value()));
    }
    @PostMapping
    public ResponseEntity<?>  create(@Valid @RequestBody DepartmentRequestDTO departmentRequestDTO) {
        DepartmentResponseDTO departmentResponseDTO = departmentService.create(departmentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseWrapper.success(departmentResponseDTO,"Thêm mới thành công",HttpStatus.CREATED.value()));
    }
}
