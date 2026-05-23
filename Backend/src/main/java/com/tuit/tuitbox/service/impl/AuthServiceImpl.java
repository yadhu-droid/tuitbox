package com.tuit.tuitbox.service.impl;

import com.tuit.tuitbox.dto.LoginRequest;
import com.tuit.tuitbox.dto.LoginResponse;
import com.tuit.tuitbox.dto.RegisterRequest;
import com.tuit.tuitbox.dto.StudentDto;
import com.tuit.tuitbox.model.Parent;
import com.tuit.tuitbox.model.Student;
import com.tuit.tuitbox.model.User;
import com.tuit.tuitbox.repository.ParentRepository;
import com.tuit.tuitbox.repository.StudentRepository;
import com.tuit.tuitbox.repository.UserRepository;
import com.tuit.tuitbox.service.AuthService;
import com.tuit.tuitbox.service.EmailService;
import com.tuit.tuitbox.util.HashUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private EmailService emailService;

    @Transactional
    public LoginResponse register(RegisterRequest request) {
        // 1. Validate email uniqueness
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email is already registered");
        }

        // 2. Hash Password
        String hashedPassword = HashUtil.hashPassword(request.getPassword());

        // 3. Save Base User
        User user = new User(
                request.getEmail(),
                hashedPassword,
                request.getName(),
                request.getRole().toUpperCase()
        );
        user = userRepository.save(user);

        Long roleId = null;
        List<StudentDto> linkedStudents = new ArrayList<>();

        // 4. Initialize Role Specific Tables
        if ("PARENT".equals(user.getRole())) {
            Parent parent = new Parent(user);
            parent = parentRepository.save(parent);
            roleId = parent.getId();

            // Auto-link student if family code is supplied during sign-up
            if (request.getFamilyCode() != null && !request.getFamilyCode().trim().isEmpty()) {
                Optional<Student> studentOpt = studentRepository.findByFamilyCode(request.getFamilyCode().trim());
                if (studentOpt.isPresent()) {
                    Student student = studentOpt.get();
                    student.setParent(parent);
                    studentRepository.save(student);
                    linkedStudents.add(new StudentDto(student.getId(), student.getUser().getName(), student.getFamilyCode()));
                }
            }
        } else if ("STUDENT".equals(user.getRole())) {
            // Generate a unique 8-character Family Code
            String familyCode = "STU-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
            Student student = new Student(user, familyCode);
            student = studentRepository.save(student);
            roleId = student.getId();
        }

        // 5. Send Welcome Email in background to yadhuc700@gmail.com / registrant
        final String recipientEmail = user.getEmail();
        final String recipientName = user.getName();
        final String userRole = user.getRole();
        new Thread(() -> {
            emailService.sendWelcomeEmail(recipientEmail, recipientName, userRole);
        }).start();

        return new LoginResponse(
                user.getId(),
                roleId,
                user.getEmail(),
                user.getName(),
                user.getRole(),
                linkedStudents
        );
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        // 1. Look up user
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        // 2. Verify hashed password
        String inputHashed = HashUtil.hashPassword(request.getPassword());
        if (!user.getPassword().equals(inputHashed)) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        Long roleId = null;
        List<StudentDto> linkedStudents = new ArrayList<>();

        // 3. Extract Role Information
        if ("PARENT".equals(user.getRole())) {
            Parent parent = parentRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new IllegalStateException("Parent profile not found for user"));
            roleId = parent.getId();

            // Map linked students
            linkedStudents = parent.getStudents().stream()
                    .map(s -> new StudentDto(s.getId(), s.getUser().getName(), s.getFamilyCode()))
                    .collect(Collectors.toList());

        } else if ("STUDENT".equals(user.getRole())) {
            Student student = studentRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new IllegalStateException("Student profile not found for user"));
            roleId = student.getId();
        }

        return new LoginResponse(
                user.getId(),
                roleId,
                user.getEmail(),
                user.getName(),
                user.getRole(),
                linkedStudents
        );
    }


}
