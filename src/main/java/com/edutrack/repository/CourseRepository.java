package com.edutrack.repository;

import com.edutrack.entity.Course;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Find courses by instructor name
    List<Course> findByInstructorContainingIgnoreCase(String instructor);
}
