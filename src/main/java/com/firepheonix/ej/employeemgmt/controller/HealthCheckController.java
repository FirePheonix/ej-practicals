package com.firepheonix.ej.employeemgmt.controller;

import com.firepheonix.ej.employeemgmt.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthCheckController {

    @GetMapping("/hello")
    public String hello() {
        return "Employee Management API is running.";
    }

    @GetMapping("/api/status")
    public Map<String, String> status() {
        return Map.of(
                "service", "employee-management",
                "version", "0.0.1-SNAPSHOT"
        );
    }

    @GetMapping("/employees/preview")
    public Employee previewEmployee() {
        return new Employee(
                "Aisha Khan",
                "aisha.khan@company.example",
                "Software Engineer"
        );
    }
}