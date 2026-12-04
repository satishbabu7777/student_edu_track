package com.edutrack.controller;

import com.edutrack.entity.Course;
import com.edutrack.service.CourseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@Tag(name = "Course API", description = "Course management operations")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    @Operation(summary = "Create a new course")
    public ResponseEntity<Course> createCourse(
            @Valid @RequestBody Course course) {

        Course savedCourse = courseService.create(course);

        return new ResponseEntity<>(
                savedCourse,
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {

        List<Course> courses = courseService.getAll();

        return ResponseEntity.ok(courses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(
            @PathVariable Long id) {

        Course course = courseService.getById(id);

        return ResponseEntity.ok(course);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody Course course) {

        Course updatedCourse = courseService.update(id, course);

        return ResponseEntity.ok(updatedCourse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Course> patchCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        Course updatedCourse = courseService.patch(id, course);

        return ResponseEntity.ok(updatedCourse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(
            @PathVariable Long id) {

        courseService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/instructor/{name}")
    public ResponseEntity<List<Course>> getCoursesByInstructor(
            @PathVariable String name) {

        List<Course> courses =
                courseService.findByInstructor(name);

        return ResponseEntity.ok(courses);
    }
}
