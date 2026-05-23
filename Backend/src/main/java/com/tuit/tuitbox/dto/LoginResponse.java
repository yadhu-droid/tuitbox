package com.tuit.tuitbox.dto;

import java.util.List;

public class LoginResponse {
    private Long userId;
    private Long roleId; // Parent ID or Student ID
    private String email;
    private String name;
    private String role;
    private List<StudentDto> linkedStudents;

    public LoginResponse() {}

    public LoginResponse(Long userId, Long roleId, String email, String name, String role, List<StudentDto> linkedStudents) {
        this.userId = userId;
        this.roleId = roleId;
        this.email = email;
        this.name = name;
        this.role = role;
        this.linkedStudents = linkedStudents;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<StudentDto> getLinkedStudents() {
        return linkedStudents;
    }

    public void setLinkedStudents(List<StudentDto> linkedStudents) {
        this.linkedStudents = linkedStudents;
    }
}
