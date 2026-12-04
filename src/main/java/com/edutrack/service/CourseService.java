package com.edutrack.service;

import com.edutrack.entity.Course;
import com.edutrack.exception.CourseNotFoundException;
import com.edutrack.repository.CourseRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courses;

    public CourseService(CourseRepository courses) {
        this.courses = courses;
    }

    //Create a new course
    public Course create(Course course) {

        course.setId(null);

        return courses.save(course);
    }

    //Get all courses
    public List<Course> getAll() {

        return courses.findAll();
    }

    //Get course by ID
    public Course getById(Long id) {

        return courses.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course ID " + id + " not found"
                        )
                );
    }

    //Full update course
    public Course update(Long id, Course input) {

        Course course = getById(id);

        course.setTitle(input.getTitle());
        course.setDescription(input.getDescription());
        course.setDuration(input.getDuration());
        course.setInstructor(input.getInstructor());

        return courses.save(course);
    }

    //Partial update course
    @Transactional
    public Course patch(Long id, Course input) {

        Course course = getById(id);

        if (input.getTitle() != null) {
            course.setTitle(input.getTitle());
        }

        if (input.getDescription() != null) {
            course.setDescription(input.getDescription());
        }

        if (input.getDuration() != 0) {
            course.setDuration(input.getDuration());
        }

        if (input.getInstructor() != null) {
            course.setInstructor(input.getInstructor());
        }

        return courses.save(course);
    }

    //Delete course and its students
    @Transactional
    public void delete(Long id) {

        Course course = getById(id);

        courses.delete(course);
    }

    //Find courses by instructor name
    public List<Course> findByInstructor(String instructor) {

        return courses.findByInstructorContainingIgnoreCase(instructor);
    }
}
