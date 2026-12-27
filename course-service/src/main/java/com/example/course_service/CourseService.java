package com.example.course_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@SpringBootApplication
public class CourseService {

    public static void main(String[] args) {
        SpringApplication.run(CourseService.class, args);
    }
}