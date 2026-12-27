package com.example.student_service.repository;

import com.example.student_service.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private List<Student> students = new ArrayList<>();

    public StudentRepository() {

        students.add(new Student(
                "101",
                "Ahmad",
                "ahmad@example.com",
                "Computer Science",
                2
        ));

        students.add(new Student(
                "102",
                "Reem",
                "reem@example.com",
                "Software Engineering",
                3
        ));
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }

    public Student findById(String id) {
        return students.stream()
                .filter(student ->
                        student.getStudentId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));
    }

    public List<Student> findAll() {
        return students;
    }

    // Additional method required for PUT
    public Student update(String id, Student input) {

        Student student = findById(id);

        student.setName(input.getName());
        student.setEmail(input.getEmail());
        student.setMajor(input.getMajor());
        student.setYear(input.getYear());

        return student;
    }

    // Additional method required for DELETE
    public void delete(String id) {
        students.remove(findById(id));
    }
}