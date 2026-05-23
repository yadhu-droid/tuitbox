package com.tuit.tuitbox.dto;

public class LinkStudentRequest {
    private Long parentId;
    private String familyCode;

    public LinkStudentRequest() {}

    public LinkStudentRequest(Long parentId, String familyCode) {
        this.parentId = parentId;
        this.familyCode = familyCode;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public String getFamilyCode() {
        return familyCode;
    }

    public void setFamilyCode(String familyCode) {
        this.familyCode = familyCode;
    }
}
