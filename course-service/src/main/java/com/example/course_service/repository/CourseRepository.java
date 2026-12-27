package com.example.course_service.repository;

import com.example.course_service.model.Course;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public class CourseRepository {

    private List<Course> courses = new ArrayList<>();

    // APPROVED ADDITION: Student-course associations
    private Map<String, List<Long>> studentCourses = new HashMap<>();

    public CourseRepository() {

        courses.add(new Course(1L, "DIS",
                "Distributed Systems", 3,
                "Informatics", "Instructor 1"));

        courses.add(new Course(2L, "CC",
                "Cloud Computing", 3,
                "Informatics", "Instructor 2"));

        courses.add(new Course(3L, "DB",
                "Databases", 3,
                "Informatics", "Instructor 3"));

        // APPROVED ADDITION: Sample student enrollments
        studentCourses.put("101", List.of(1L, 2L));
        studentCourses.put("102", List.of(2L, 3L));
    }

    public Course addCourse(Course course) {
        courses.add(course);
        return course;
    }

    public List<Course> findAll() {
        return courses;
    }

    // APPROVED ADDITION: Retrieve courses by student ID
    public List<Course> findByStudentId(String studentId) {

        List<Long> courseIds = studentCourses.get(studentId);

        List<Course> result = new ArrayList<>();

        if (courseIds != null) {
            for (Course course : courses) {
                if (courseIds.contains(course.getId())) {
                    result.add(course);
                }
            }
        }

        return result;
    }
}