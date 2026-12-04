package com.edutrack.controller;

import com.edutrack.entity.Student;
import com.edutrack.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // POST /courses/{courseId}/students
    @PostMapping("/courses/{courseId}/students")
    public ResponseEntity<Student> enroll(
            @PathVariable Long courseId,
            @Valid @RequestBody Student student) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.enroll(courseId, student));
    }

    // GET /courses/{courseId}/students
    @GetMapping("/courses/{courseId}/students")
    public List<Student> byCourse(
            @PathVariable Long courseId) {

        return service.byCourse(courseId);
    }

    // GET /students/{id}
    @GetMapping("/students/{id}")
    public Student getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // PUT /students/{id}
    @PutMapping("/students/{id}")
    public Student update(
            @PathVariable Long id,
            @Valid @RequestBody Student student) {

        return service.update(id, student);
    }

    // PATCH /students/{id}
    @PatchMapping("/students/{id}")
    public Student patch(
            @PathVariable Long id,
            @RequestBody Student student) {

        return service.patch(id, student);
    }

    // DELETE /students/{id}
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    // GET /courses/{courseId}/students/active
    @GetMapping("/courses/{courseId}/students/active")
    public List<Student> activeStudents(
            @PathVariable Long courseId) {

        return service.activeStudents(courseId);
    }

    // GET /students/search?name=Satish
    @GetMapping("/students/search")
    public List<Student> search(
            @RequestParam String name) {

        return service.searchByName(name);
    }

    // GET /courses/{courseId}/students/count
    @GetMapping("/courses/{courseId}/students/count")
    public Map<String, Long> count(
            @PathVariable Long courseId) {

        return Map.of(
                "courseId", courseId,
                "studentCount",
                service.countByCourse(courseId)
        );
    }
}
