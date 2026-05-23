package com.tuit.tuitbox.service;

import com.tuit.tuitbox.dto.LinkStudentRequest;
import com.tuit.tuitbox.dto.StudentDto;

import java.util.List;

public interface ParentService {

    List<StudentDto> linkStudent(LinkStudentRequest request);

}
