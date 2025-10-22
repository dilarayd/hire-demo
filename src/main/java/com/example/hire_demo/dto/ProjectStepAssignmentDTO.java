package com.example.hire_demo.dto;

import java.time.LocalDate;

public record ProjectStepAssignmentDTO(
        Long id,
        String projectName,
        String stepName,
        String responsibleUserEmail,
        LocalDate startDate,
        LocalDate endDate,
        String status
) { }
