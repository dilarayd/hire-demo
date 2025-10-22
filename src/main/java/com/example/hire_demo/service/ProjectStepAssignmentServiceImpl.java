package com.example.hire_demo.service;

import com.example.hire_demo.dto.ProjectStepAssignmentDTO;
import com.example.hire_demo.entity.Project;
import com.example.hire_demo.entity.ProjectStepAssignment;
import com.example.hire_demo.entity.RecruitmentStep;
import com.example.hire_demo.entity.User;
import com.example.hire_demo.repository.ProjectRepository;
import com.example.hire_demo.repository.ProjectStepAssignmentRepository;
import com.example.hire_demo.repository.RecruitmentStepRepository;
import com.example.hire_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProjectStepAssignmentServiceImpl implements ProjectStepAssignmentService {
    private final ProjectStepAssignmentRepository assignmentRepository;
    private final ProjectRepository projectRepository;
    private final RecruitmentStepRepository stepRepository;
    private final UserRepository userRepository;

    @Override
    public ProjectStepAssignmentDTO create(ProjectStepAssignment projectStepAssignment){
        Project project = projectRepository.findById(projectStepAssignment.getProject().getId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        RecruitmentStep step = stepRepository.findById(projectStepAssignment.getStep().getId())
                .orElseThrow(() -> new RuntimeException("Step not found"));

        User user = userRepository.findById(projectStepAssignment.getResponsibleUser().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        projectStepAssignment.setProject(project);
        projectStepAssignment.setStep(step);
        projectStepAssignment.setResponsibleUser(user);

        ProjectStepAssignment saved = assignmentRepository.save(projectStepAssignment);

        return mapToDTO (saved);

    }



    @Override
    public List<ProjectStepAssignmentDTO> getAll() {
        return assignmentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public ProjectStepAssignmentDTO getById(Long id) {
        ProjectStepAssignment assignment=assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));
        return mapToDTO(assignment);
    }

    @Override
    public void delete(Long id) {
        assignmentRepository.deleteById(id);
    }

    private ProjectStepAssignmentDTO mapToDTO(ProjectStepAssignment assignment) {
        return new ProjectStepAssignmentDTO(
                assignment.getId(),
                assignment.getProject().getName(),
                assignment.getStep().getStepName(),
                assignment.getResponsibleUser().getEmail(),
                assignment.getStartDate(),
                assignment.getEndDate(),
                assignment.getStatus().name()
        );
    }
}
