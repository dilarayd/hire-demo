package com.example.hire_demo.entity;
import com.example.hire_demo.entity.enums.ProjectStepAssignmentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ProjectStepAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne
    @JoinColumn(name = "step_id")
    private RecruitmentStep step;

    @ManyToOne
    @JoinColumn(name = "responsible_user_id")
    private User responsibleUser;

    private LocalDate startDate;
    private LocalDate endDate;
    private boolean notifyByEmail;

    @Enumerated(EnumType.STRING)
    private ProjectStepAssignmentStatus status = ProjectStepAssignmentStatus.PENDING;

}
