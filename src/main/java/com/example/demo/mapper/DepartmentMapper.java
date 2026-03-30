package com.example.demo.mapper;

import com.example.demo.dto.DepartmentDTO;
import com.example.demo.model.Department;
import org.hibernate.Hibernate;

import java.util.stream.Collectors;

public class DepartmentMapper {

    public static DepartmentDTO toDTO(Department entity) {
        if (entity == null) return null;

        DepartmentDTO dto = new DepartmentDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());

        // We only map Employees if they were explicitly fetched (e.g. via @EntityGraph or JOIN FETCH).
        // If they are a LAZY proxy, we ignore them, preventing the N+1 problem and avoiding LazyInitializationException!
        if (Hibernate.isInitialized(entity.getEmployees()) && entity.getEmployees() != null) {
            dto.setEmployees(entity.getEmployees().stream()
                .map(EmployeeMapper::toDTO)
                .collect(Collectors.toList()));
        }

        return dto;
    }
}
