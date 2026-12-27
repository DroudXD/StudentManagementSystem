package com.example.course_service.controller;

import com.example.course_service.model.Course;
import com.example.course_service.repository.CourseRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseRepository repository;

    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return repository.addCourse(course);
    }

    @GetMapping
    public List<Course> findAll() {
        return repository.findAll();
    }

    @GetMapping("/student/{studentId}")
    public List<Course> findByStudentId(
            @PathVariable("studentId") String studentId) {

        return repository.findByStudentId(studentId);
    }
}