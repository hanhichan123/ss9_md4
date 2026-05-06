package com.ra.service.impl;

import com.ra.config.exception.HttpConflict;
import com.ra.dto.deparment.request.DepartmentRequestDTO;
import com.ra.dto.deparment.response.DepartmentResponseDTO;
import com.ra.entity.Department;
import com.ra.mapper.DepartmentMapper;
import com.ra.repository.DepartmentRepository;
import com.ra.service.DepartmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public List<DepartmentResponseDTO> findAll() {
        List<Department>  departmentList = departmentRepository.findAll();
        return departmentMapper.toDepartmentReponseDTO(departmentList);
    }

    @Override
    public DepartmentResponseDTO findById(Long id) {
        Department  department = departmentRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Department not found"));
        return departmentMapper.toDepartmentReponseDTO(department);
    }

    @Override
    public DepartmentResponseDTO create(DepartmentRequestDTO departmentRequestDTO) {
        //kiểm tra xem tên phòng ban đã tồn tại hay chưa
        if(departmentRepository.existsByName(departmentRequestDTO.getName())) {
            throw new HttpConflict("Tên phòng ban đã tồn tại !");
        }
        /*dùng thủ công*/
//        Department department = Department
//                .builder()
//                .name(departmentRequestDTO.getName())
//                .description(departmentRequestDTO.getDescription())
//                .build();
//        Department departmentNew =  departmentRepository.save(department);
//        return DepartmentResponseDTO
//                .builder().id(department.getId())
//                .name(departmentNew.getName())
//                .description(departmentNew.getDescription())
//                .build();
        // dùng strucstMapper
        // convert DTO-> entity
        Department department = departmentRepository.save(departmentMapper.toDepartment(departmentRequestDTO));
        return departmentMapper.toDepartmentReponseDTO(department);
    }
}
