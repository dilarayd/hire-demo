package com.example.hire_demo.service;

import com.example.hire_demo.dto.CandidateProjectDTO;
import com.example.hire_demo.entity.Candidate;
import com.example.hire_demo.entity.CandidateProject;
import com.example.hire_demo.entity.Project;
import com.example.hire_demo.mapper.CandidateProjectMapper;
import com.example.hire_demo.repository.CandidateProjectRepository;
import com.example.hire_demo.repository.CandidateRepository;
import com.example.hire_demo.repository.ProjectRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidateProjectServiceImpl implements CandidateProjectService {

    private final CandidateProjectRepository repository;
    private final CandidateRepository candidateRepository;
    private final ProjectRepository projectRepository;
    private final CandidateProjectMapper mapper;

    @Override
    public CandidateProjectDTO create(CandidateProject candidateProject) {

        Candidate candidate = candidateRepository.findById(candidateProject.getCandidate().getId())
                .orElseThrow(() -> new EntityNotFoundException("Candidate not found"));
        Project project = projectRepository.findById(candidateProject.getProject().getId())
                .orElseThrow(() -> new EntityNotFoundException("Project not found"));

        candidateProject.setCandidate(candidate);
        candidateProject.setProject(project);

        CandidateProject saved = repository.save(candidateProject);

        return mapper.toDTO(saved);
    }

    @Override
    public List<CandidateProjectDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public CandidateProjectDTO getById(Long id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("CandidateProject not found"));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
