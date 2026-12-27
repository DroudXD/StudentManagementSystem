package com.example.student_service.controller;

import com.example.student_service.model.Student;
import com.example.student_service.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.student_service.client.CourseClient;
@RestController
@RequestMapping("/api/students")
//This defines the common URL path for all the endpoints inside our Controller.
public class StudentController {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private CourseClient courseClient;
        
        
    @PostMapping
    public Student add(@RequestBody Student student) { //deserialization happens here
        return repository.addStudent(student);
    }

    @GetMapping
    public List<Student> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable("id") String id) {
        return repository.findById(id);
    }

    // Additional endpoint required for PUT
    @PutMapping("/{id}")
    public Student update(@PathVariable("id") String id,
                          @RequestBody Student student) {

        return repository.update(id, student);
    }

    // Additional endpoint required for DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") String id) {
        repository.delete(id);
    }
        @GetMapping("/{id}/details")
    public Student details(@PathVariable("id") String id) {

        Student record = repository.findById(id);

        Student student = new Student(
                record.getStudentId(),
                record.getName(),
                record.getEmail(),
                record.getMajor(),
                record.getYear()
        );

        student.setCourses(
                courseClient.findByStudentId(student.getStudentId())
        );

        return student;
    }
}