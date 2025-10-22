package com.example.hire_demo.dto;


import java.time.LocalDateTime;

public record CandidateProjectDTO(
        Long id,
        String candidateName,
        String projectName,
        String status,
        LocalDateTime appliedAt
) {
}
