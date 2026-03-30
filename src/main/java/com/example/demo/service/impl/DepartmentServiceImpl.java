package com.example.demo.service.impl;

import com.example.demo.dto.DepartmentDTO;
import com.example.demo.mapper.DepartmentMapper;
import com.example.demo.model.Department;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentDTO> getDepartmentsNPlusOneTrigger() {
        List<Department> departments = departmentRepository.findAll();
        departments.forEach(d -> d.getEmployees().size()); 
        return departments.stream().map(DepartmentMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentDTO> getDepartmentsWithJoinFetch() {
        return departmentRepository.findAllWithEmployeesJoinFetch().stream()
                .map(DepartmentMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentDTO> getDepartmentsWithEntityGraph() {
        return departmentRepository.findAllWithEmployeesEntityGraph().stream()
                .map(DepartmentMapper::toDTO).collect(Collectors.toList());
    }
}
