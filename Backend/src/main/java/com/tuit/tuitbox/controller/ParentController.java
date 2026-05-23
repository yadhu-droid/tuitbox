package com.tuit.tuitbox.controller;

import com.tuit.tuitbox.dto.LinkStudentRequest;
import com.tuit.tuitbox.dto.StudentDto;
import com.tuit.tuitbox.service.ParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/parent")
@CrossOrigin(origins = "http://localhost:4200")
public class ParentController {

    @Autowired
    private ParentService parentService;

    @PostMapping("/link")
    public ResponseEntity<?> linkStudent(@RequestBody LinkStudentRequest request) {
        try {
            List<StudentDto> linked = parentService.linkStudent(request);
            return ResponseEntity.ok(linked);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("message", "An unexpected error occurred while linking child."));
        }
    }
}
