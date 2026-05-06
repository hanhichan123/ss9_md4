package com.ra.dto.deparment.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DepartmentRequestDTO {
    @NotBlank(message = "tên phòng ban không được để rỗng")
    private String name;
    private String description;
}
