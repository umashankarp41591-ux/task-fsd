package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/student")
    public String student() {
        return "Welcome to Student Management System";
    }

    @GetMapping("/college")
    public String college() {
        return "Your College Name";
    }

    @GetMapping("/course")
    public String course() {
        return "Java Full Stack Development";
    }

    @GetMapping("/home")
    public String home() {
        return "Welcome to Home Page";
    }

    @GetMapping("/about")
    public String about() {
        return "About Our Application";
    }

    @GetMapping("/contact")
    public String contact() {
        return "Contact Us";
    }

    @GetMapping("/services")
    public String services() {
        return "Our Services";
    }

    @GetMapping("/api/company")
    public String company() {
        return "Your Company Name";
    }

    @GetMapping("/api/trainer")
    public String trainer() {
        return "Your Trainer Name";
    }

    @GetMapping("/api/department")
    public String department() {
        return "Computer Science and Business Systems";
    }

    @GetMapping("/api/location")
    public String location() {
        return "Karnataka";
    }

    @GetMapping("/api/status")
    public String status() {
        return "Server is running successfully";
    }
}