package com.example.demo.mapper;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.dto.AddressDTO;
import com.example.demo.dto.ProjectDTO;
import com.example.demo.model.Employee;
import org.hibernate.Hibernate;

import java.util.stream.Collectors;

/**
 * Manual Mapper class. 
 * In production, you might use MapStruct to auto-generate this,
 * but writing it manually is crucial for understanding how to handle LAZY relationships.
 */
public class EmployeeMapper {

    public static EmployeeDTO toDTO(Employee entity) {
        if (entity == null) return null;

        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());

        // Safe mapping of Lazy Department
        if (Hibernate.isInitialized(entity.getDepartment()) && entity.getDepartment() != null) {
            dto.setDepartmentName(entity.getDepartment().getName());
            dto.setDepartmentId(entity.getDepartment().getId());
        }

        // Safe mapping of Lazy Address
        if (Hibernate.isInitialized(entity.getAddress()) && entity.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setId(entity.getAddress().getId());
            addressDTO.setStreet(entity.getAddress().getStreet());
            addressDTO.setCity(entity.getAddress().getCity());
            dto.setAddress(addressDTO);
        }

        // Safe mapping of Lazy Projects
        if (Hibernate.isInitialized(entity.getProjects()) && entity.getProjects() != null) {
            dto.setProjects(entity.getProjects().stream().map(p -> {
                ProjectDTO pDto = new ProjectDTO();
                pDto.setId(p.getId());
                pDto.setTitle(p.getTitle());
                return pDto;
            }).collect(Collectors.toList()));
        }

        return dto;
    }

    public static Employee toEntity(EmployeeDTO dto) {
        if (dto == null) return null;
        
        Employee entity = new Employee();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        
        // When converting back to Entity (e.g., during Create/Update),
        // we usually look up the Department by ID in the Service layer, 
        // rather than doing it blindly in the Mapper.
        return entity;
    }
}
