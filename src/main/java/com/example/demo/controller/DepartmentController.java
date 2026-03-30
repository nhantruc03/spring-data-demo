package com.example.demo.controller;

import com.example.demo.dto.DepartmentDTO;
import com.example.demo.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping("/lazy-batch")
    public ResponseEntity<List<DepartmentDTO>> getDepartmentsTrigger() {
        return ResponseEntity.ok(departmentService.getDepartmentsNPlusOneTrigger());
    }

    @GetMapping("/join-fetch")
    public ResponseEntity<List<DepartmentDTO>> getDepartmentsJoinFetch() {
        return ResponseEntity.ok(departmentService.getDepartmentsWithJoinFetch());
    }

    @GetMapping("/entity-graph")
    public ResponseEntity<List<DepartmentDTO>> getDepartmentsEntityGraph() {
        return ResponseEntity.ok(departmentService.getDepartmentsWithEntityGraph());
    }
}
