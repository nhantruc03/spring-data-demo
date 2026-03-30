package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

/**
 * Notice: We NO LONGER NEED @JsonIgnoreProperties or @JsonIgnore anywhere!
 * Because we use DTOs, Jackson never serializes these entities directly.
 * Persistence is now 100% decoupled from Presentation.
 */
@Entity
@Table(name = "departments")
@Data
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
    @org.hibernate.annotations.BatchSize(size = 10)
    private List<Employee> employees;
}
