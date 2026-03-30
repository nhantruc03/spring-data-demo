package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class EmployeeDTO {
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Email should be valid")
    private String email;

    // We can flat-map the department name or ID, or include a nested DepartmentDTO
    private String departmentName;
    private Long departmentId;

    // Nested DTOs (preventing infinite recursion securely)
    private AddressDTO address;
    private List<ProjectDTO> projects;
}
