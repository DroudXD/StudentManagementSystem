package com.example.student_service.model;

public class Course {

    private Long id;
    private String courseCode;
    private String name;
    private Integer credits;
    private String department;
    private String instructor;

    public Course() {
    }

    public Course(Long id, String courseCode,
            String name, Integer credits,
            String department, String instructor) {

        this.id = id;
        this.courseCode = courseCode;
        this.name = name;
        this.credits = credits;
        this.department = department;
        this.instructor = instructor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
}