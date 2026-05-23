package com.tuit.tuitbox.repository;

import com.tuit.tuitbox.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByFamilyCode(String familyCode);
    Optional<Student> findByUserId(Long userId);
}
