package com.example.demo.repository;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    // Changed from findByDepartment(String) to findByDepartmentName(String) 
    // This demonstrates traversing relationships in derived queries! 
    // Spring translates this to a JOIN automatically!
    List<Employee> findByDepartmentName(String departmentName);

    // Custom JPQL traversing the relationship
    @Query("SELECT e FROM Employee e WHERE e.name LIKE %:keyword% OR e.email LIKE %:keyword%")
    List<Employee> searchEmployees(@Param("keyword") String keyword);

    /**
     * Native Query update:
     * We join the departments table because native queries write Raw SQL against the specific table schema.
     */
    @Query(value = "SELECT e.* FROM employees e JOIN departments d ON e.department_id = d.id WHERE d.name = :dept LIMIT 1", nativeQuery = true)
    Optional<Employee> findAnyInDepartmentNative(@Param("dept") String department);
}
