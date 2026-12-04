package com.edutrack.service;

import com.edutrack.entity.Course;
import com.edutrack.entity.Student;
import com.edutrack.entity.StudentStatus;

import com.edutrack.exception.CourseNotFoundException;
import com.edutrack.exception.StudentNotFoundException;
import com.edutrack.exception.DuplicateEmailException;

import com.edutrack.repository.CourseRepository;
import com.edutrack.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository students;
    private final CourseRepository courses;

    public StudentService(
            StudentRepository students,
            CourseRepository courses) {
        this.students = students;
        this.courses = courses;
    }

    // 1. Enroll student into a course
    public Student enroll(Long courseId, Student student) {

        Course course = courses.findById(courseId)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course ID " + courseId + " not found"
                        )
                );

        if (students.existsByEmail(student.getEmail())) {
            throw new DuplicateEmailException(
                    "Email already registered: " + student.getEmail()
            );
        }

        student.setId(null);
        student.setCourse(course);

        if (student.getStatus() == null) {
            student.setStatus(StudentStatus.ACTIVE);
        }

        return students.save(student);
    }

    // 2. Get all students in a course
    public List<Student> byCourse(Long courseId) {

        if (!courses.existsById(courseId)) {
            throw new CourseNotFoundException(
                    "Course ID " + courseId + " not found"
            );
        }

        return students.findByCourse_Id(courseId);
    }

    // 3. Get student by ID
    public Student findById(Long id) {

        return students.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student ID " + id + " not found"
                        )
                );
    }

    // 4. Full update student
    public Student update(Long id, Student input) {

        Student student = findById(id);

        if (students.existsByEmailAndIdNot(
                input.getEmail(), id)) {

            throw new DuplicateEmailException(
                    "Email already registered: " + input.getEmail()
            );
        }

        student.setName(input.getName());
        student.setEmail(input.getEmail());
        student.setPhone(input.getPhone());
        student.setStatus(input.getStatus());
        student.setEnrolledOn(input.getEnrolledOn());

        return students.save(student);
    }

    // 5. Partial update student
    @Transactional
    public Student patch(Long id, Student input) {

        Student student = findById(id);

        if (input.getEmail() != null &&
                students.existsByEmailAndIdNot(
                        input.getEmail(), id)) {

            throw new DuplicateEmailException(
                    "Email already registered: " + input.getEmail()
            );
        }

        if (input.getName() != null) {
            student.setName(input.getName());
        }

        if (input.getEmail() != null) {
            student.setEmail(input.getEmail());
        }

        if (input.getPhone() != null) {
            student.setPhone(input.getPhone());
        }

        if (input.getStatus() != null) {
            student.setStatus(input.getStatus());
        }

        if (input.getEnrolledOn() != null) {
            student.setEnrolledOn(input.getEnrolledOn());
        }

        return students.save(student);
    }

    // 6. Delete student
    public void delete(Long id) {
        Student student = findById(id);
        students.delete(student);
    }

    // 7. Get active students in a course
    public List<Student> activeStudents(Long courseId) {

        if (!courses.existsById(courseId)) {
            throw new CourseNotFoundException(
                    "Course ID " + courseId + " not found"
            );
        }

        return students.findByCourse_IdAndStatus(
                courseId,
                StudentStatus.ACTIVE
        );
    }

    // 8. Search students by name
    public List<Student> searchByName(String name) {

        return students.findByNameContainingIgnoreCase(name);
    }

    // 9. Count students in a course
    public long countByCourse(Long courseId) {

        if (!courses.existsById(courseId)) {
            throw new CourseNotFoundException(
                    "Course ID " + courseId + " not found"
            );
        }

        return students.countByCourse_Id(courseId);
    }
}
