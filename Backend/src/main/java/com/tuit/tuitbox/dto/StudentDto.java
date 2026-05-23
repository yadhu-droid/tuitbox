package com.tuit.tuitbox.dto;

public class StudentDto {
    private Long id;
    private String name;
    private String familyCode;

    public StudentDto() {}

    public StudentDto(Long id, String name, String familyCode) {
        this.id = id;
        this.name = name;
        this.familyCode = familyCode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFamilyCode() {
        return familyCode;
    }

    public void setFamilyCode(String familyCode) {
        this.familyCode = familyCode;
    }
}
