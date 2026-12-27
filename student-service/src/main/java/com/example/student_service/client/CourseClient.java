package com.example.student_service.client;

import com.example.student_service.model.Course;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import java.util.List;

@HttpExchange
public interface CourseClient {

    @GetExchange("/api/courses/student/{studentId}")
    public List<Course> findByStudentId(
            @PathVariable("studentId") String studentId);
}