package com.example.authuserservice.repository;

import com.example.authuserservice.dto.UserBriefDto;
import com.example.authuserservice.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Page<User> findAll(Specification<User> spec, Pageable pageable);
    boolean existsByUsernameOrEmail(String username, String email);
    @Query("SELECT u FROM User u WHERE u.id IN :ids")
    List<User> findAllByIds(@Param("ids") List<Long> ids);
    @Query("SELECT new com.example.authuserservice.dto.UserBriefDto(u.id, u.name, u.surname, u.email, u.role) FROM User u WHERE u.id IN :ids")
    List<UserBriefDto> findBriefByIds(@Param("ids") List<Long> ids);
    @Query(value = "SELECT EXISTS(SELECT 1 FROM users WHERE id = :id)", nativeQuery = true)
    boolean existsByIdNative(@Param("id") Long id);
}