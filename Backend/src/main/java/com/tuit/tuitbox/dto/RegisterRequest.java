package com.tuit.tuitbox.dto;

public class RegisterRequest {
    private String email;
    private String password;
    private String name;
    private String role; // TEACHER, PARENT, STUDENT
    private String familyCode; // Optional, auto-links student on sign-up if parent

    public RegisterRequest() {}

    public RegisterRequest(String email, String password, String name, String role, String familyCode) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.role = role;
        this.familyCode = familyCode;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public String getFamilyCode() {
        return familyCode;
    }

    public void setFamilyCode(String familyCode) {
        this.familyCode = familyCode;
    }
}
