package com.example.student_service.model;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private String studentId;
    private String name;
    private String email;
    private String major;
    private Integer year;
    private List<Course> courses = new ArrayList<>();

    public Student() {
    }

    public Student(String studentId, String name,
                   String email, String major, Integer year) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.major = major;
        this.year = year;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }
    
    public List<Course> getCourses() {
    return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

}