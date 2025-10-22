package com.example.hire_demo.controller;

import com.example.hire_demo.dto.ProjectStepAssignmentDTO;
import com.example.hire_demo.entity.ProjectStepAssignment;
import com.example.hire_demo.service.ProjectStepAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assignments")
@RequiredArgsConstructor
public class ProjectStepAssignmentController {
    private final ProjectStepAssignmentService assignmentService;

    @PostMapping
    public ResponseEntity<ProjectStepAssignmentDTO> create(@RequestBody ProjectStepAssignment projectStepAssignment){
        return ResponseEntity.ok(assignmentService.create(projectStepAssignment));
    }

    @GetMapping
    public ResponseEntity<List<ProjectStepAssignmentDTO>> getAll(){
        return ResponseEntity.ok(assignmentService.getAll());

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectStepAssignmentDTO> getAssignmentById(@PathVariable Long id){
        return ResponseEntity.ok(assignmentService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable Long id){
        assignmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
