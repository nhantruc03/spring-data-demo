package com.example.demo.service;

import com.example.demo.dto.EmployeeDTO;
import java.util.List;

/**
 * Service Layer Interface.
 * BEST PRACTICE: The service layer returns DTOs to the Controller.
 * This guarantees the Controller NEVER touches a raw Entity or a Hibernate Proxy.
 */
public interface EmployeeService {
    EmployeeDTO getEmployeeById(Long id);
    List<EmployeeDTO> getAllEmployees();
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDetails);
    void deleteEmployee(Long id);

    List<EmployeeDTO> getEmployeesByDepartmentName(String departmentName);
    List<EmployeeDTO> searchEmployees(String keyword);
    EmployeeDTO getAnyInDepartment(String department);
}
