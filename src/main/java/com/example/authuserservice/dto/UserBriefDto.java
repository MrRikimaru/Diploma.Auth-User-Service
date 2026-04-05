package com.example.authuserservice.dto;

import com.example.authuserservice.entity.Role;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserBriefDto {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private Role role;

    public UserBriefDto(Long id, String name, String surname, String email, Role role) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.role = role;
    }
}