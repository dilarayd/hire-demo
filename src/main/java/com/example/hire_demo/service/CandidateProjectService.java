package com.example.hire_demo.service;

import com.example.hire_demo.dto.CandidateProjectDTO;
import com.example.hire_demo.entity.CandidateProject;

import java.util.List;

public interface CandidateProjectService {
    CandidateProjectDTO create(CandidateProject candidateProject);
    List<CandidateProjectDTO> getAll();
    CandidateProjectDTO getById(Long id);
    void delete(Long id);
}
