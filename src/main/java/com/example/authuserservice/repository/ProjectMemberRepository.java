package com.example.authuserservice.repository;

import com.example.authuserservice.dto.UserProjectRoleDto;
import com.example.authuserservice.entity.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {
    List<ProjectMember> findByUserId(Long userId);
    Optional<ProjectMember> findByUserIdAndProjectId(Long userId, Long projectId);
    @Query("SELECT COUNT(pm) FROM ProjectMember pm WHERE pm.user.id = :userId AND pm.active = true")
    int countActiveByUserId(@Param("userId") Long userId);
    List<ProjectMember> findByProjectId(Long projectId);
    List<ProjectMember> findByProjectIdAndActiveTrue(Long projectId);
    @Modifying
    @Transactional
    @Query("DELETE FROM ProjectMember pm WHERE pm.user.id = :userId AND pm.projectId = :projectId")
    void deleteByUserIdAndProjectId(@Param("userId") Long userId, @Param("projectId") Long projectId);
    @Modifying
    @Transactional
    @Query("UPDATE ProjectMember pm SET pm.active = false WHERE pm.user.id = :userId")
    void deactivateAllByUserId(@Param("userId") Long userId);
    @Query(value = "SELECT project_id FROM project_members WHERE user_id = :userId AND active = true", nativeQuery = true)
    List<Long> findActiveProjectIdsByUserId(@Param("userId") Long userId);
    @Query("SELECT new com.example.authuserservice.dto.UserProjectRoleDto(pm.user.id, pm.projectId, pm.roleInProject) " +
            "FROM ProjectMember pm WHERE (pm.user.id, pm.projectId) IN :pairs")
    List<UserProjectRoleDto> findRolesForUserProjectPairs(@Param("pairs") List<Object[]> pairs);
    boolean existsByUserIdAndProjectIdAndActiveTrue(Long userId, Long projectId);
}