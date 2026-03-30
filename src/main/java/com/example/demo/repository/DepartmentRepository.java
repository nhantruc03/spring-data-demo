package com.example.demo.repository;

import com.example.demo.model.Department;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /**
     * ❌ The N+1 PROBLEM:
     * If you call standard findAll() on this repository and then try to iterate over the List<Employee> inside each Department,
     * Hibernate will execute:
     * 1. SELECT * FROM departments; (1 query)
     * 2. SELECT * FROM employees WHERE department_id = X; (N loops/queries)
     * Total = N+1 queries. If you have 1000 departments, that's 1001 database calls! Horrible for network latency.
     */
    
    /**
     * ✅ FIX 1: JOIN FETCH (JPQL)
     * This forces Hibernate to fetch both the Department AND its employees in a single, massive LEFT JOIN operation.
     * 
     * Trade-off: It happens in memory. If a Department has 1,000,000 employees, you will load all of them into your application's RAM at once.
     * Another Trade-off: You cannot use JOIN FETCH on multiple Bags (List collections) simultaneously without getting a MultipleBagFetchException (Cartesian product issue).
     */
    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees")
    List<Department> findAllWithEmployeesJoinFetch();

    /**
     * ✅ FIX 2: @EntityGraph
     * This is a newer, declarative way to fix N+1 without writing custom JPQL JOINs.
     * It tells Spring Data to temporarily override the FetchType.LAZY property on the "employees" field,
     * making it eager *just for this specific query*.
     * 
     * Under the hood, it generates a LEFT OUTER JOIN query similar to JOIN FETCH.
     */
    @EntityGraph(attributePaths = {"employees"})
    @Query("SELECT d FROM Department d")
    List<Department> findAllWithEmployeesEntityGraph();

}
