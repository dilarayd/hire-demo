package com.example.hire_demo.controller;

import com.example.hire_demo.dto.CandidateProjectDTO;
import com.example.hire_demo.entity.CandidateProject;
import com.example.hire_demo.service.CandidateProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidate-projects")
@RequiredArgsConstructor
public class CandidateProjectController {

    private final CandidateProjectService service;

    @PostMapping
    public ResponseEntity<CandidateProjectDTO> create(@RequestBody CandidateProject candidateProject) {
        return ResponseEntity.ok(service.create(candidateProject));
    }

    @GetMapping
    public ResponseEntity<List<CandidateProjectDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidateProjectDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
