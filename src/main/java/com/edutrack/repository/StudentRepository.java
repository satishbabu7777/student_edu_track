package com.edutrack.repository;

import com.edutrack.entity.Student;
import com.edutrack.entity.StudentStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Check duplicate email
    boolean existsByEmail(String email);

    // Check duplicate email excluding current student
    boolean existsByEmailAndIdNot(String email, Long id);

    // Get all students by course ID
    List<Student> findByCourse_Id(Long courseId);

    // Get students by course ID and status
    List<Student> findByCourse_IdAndStatus(
            Long courseId,
            StudentStatus status
    );

    // Search students by name (case-insensitive)
    List<Student> findByNameContainingIgnoreCase(String name);

    // Count students by course ID
    long countByCourse_Id(Long courseId);
}
