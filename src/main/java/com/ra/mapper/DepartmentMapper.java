package com.ra.mapper;
import com.ra.dto.deparment.request.DepartmentRequestDTO;
import com.ra.dto.deparment.response.DepartmentResponseDTO;
import com.ra.entity.Department;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    // chuyển tử entity -> DTO
    DepartmentResponseDTO toDepartmentReponseDTO(Department department);
    List<DepartmentResponseDTO> toDepartmentReponseDTO(List<Department> departmentList);
    // chuyển từ DTO -> entity
    Department toDepartment(DepartmentRequestDTO departmentRequestDTO);

}
