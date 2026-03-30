package com.example.demo.service;

import com.example.demo.dto.DepartmentDTO;
import java.util.List;

public interface DepartmentService {
    List<DepartmentDTO> getDepartmentsNPlusOneTrigger();
    List<DepartmentDTO> getDepartmentsWithJoinFetch();
    List<DepartmentDTO> getDepartmentsWithEntityGraph();
}
