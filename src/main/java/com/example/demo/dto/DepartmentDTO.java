package com.example.demo.dto;

import lombok.Data;
import java.util.List;

@Data
public class DepartmentDTO {
    private Long id;
    private String name;
    
    // We optionally include employees in the Department DTO. 
    // Notice we use EmployeeDTO instead of Employee Entity!
    private List<EmployeeDTO> employees;
}
