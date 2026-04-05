package com.example.authuserservice.dto;

import com.example.authuserservice.entity.ProjectMember.ProjectRole;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserProjectRoleDto {
    private Long userId;
    private Long projectId;
    private ProjectRole role;

    public UserProjectRoleDto(Long userId, Long projectId, ProjectRole role) {
        this.userId = userId;
        this.projectId = projectId;
        this.role = role;
    }
}