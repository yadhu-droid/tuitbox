package com.tuit.tuitbox.service.impl;

import com.tuit.tuitbox.dto.LinkStudentRequest;
import com.tuit.tuitbox.dto.StudentDto;
import com.tuit.tuitbox.model.Parent;
import com.tuit.tuitbox.model.Student;
import com.tuit.tuitbox.repository.ParentRepository;
import com.tuit.tuitbox.repository.StudentRepository;
import com.tuit.tuitbox.service.ParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ParentServiceImpl implements ParentService {

    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Transactional
    public List<StudentDto> linkStudent(LinkStudentRequest request) {
        Parent parent = parentRepository.findById(request.getParentId())
                .orElseThrow(() -> new IllegalArgumentException("Parent profile not found"));

        Student student = studentRepository.findByFamilyCode(request.getFamilyCode().trim())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Family Code. Please check with your child's tutor."));

        if (student.getParent() != null) {
            if (student.getParent().getId().equals(parent.getId())) {
                throw new IllegalArgumentException("This student is already linked to your account");
            } else {
                throw new IllegalArgumentException("This student code is already linked to another parent account");
            }
        }

        // Link student to parent
        student.setParent(parent);
        studentRepository.save(student);

        // Fetch and return the updated list of linked students
        return parentRepository.findById(parent.getId()).get().getStudents().stream()
                .map(s -> new StudentDto(s.getId(), s.getUser().getName(), s.getFamilyCode()))
                .collect(Collectors.toList());
    }

}
