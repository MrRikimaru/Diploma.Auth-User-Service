package com.example.authuserservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "project_members",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_project_members_user_project", columnNames = {"user_id", "project_id"})
        },
        indexes = {
                @Index(name = "idx_project_members_user_id", columnList = "user_id"),
                @Index(name = "idx_project_members_project_id", columnList = "project_id"),
                @Index(name = "idx_project_members_role_in_project", columnList = "role_in_project")
        })
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "project_id", nullable = false)
    private Long projectId;

    @Column(name = "role_in_project", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private ProjectRole roleInProject;

    @Column(name = "joined_at", nullable = false)
    private LocalDateTime joinedAt;

    @Column(nullable = false)
    private Boolean active = true;

    public enum ProjectRole {
        MANAGER, DEVELOPER, OBSERVER
    }
}