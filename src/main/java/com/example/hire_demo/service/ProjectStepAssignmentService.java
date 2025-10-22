package com.example.hire_demo.service;

import com.example.hire_demo.dto.ProjectStepAssignmentDTO;
import com.example.hire_demo.entity.ProjectStepAssignment;

import java.util.List;
import java.util.Optional;

public interface ProjectStepAssignmentService {
    ProjectStepAssignmentDTO create(ProjectStepAssignment projectStepAssignment);
    List<ProjectStepAssignmentDTO> getAll();
    ProjectStepAssignmentDTO getById(Long id);
    void delete(Long id);
}
