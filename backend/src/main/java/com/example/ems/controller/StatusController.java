package com.example.ems.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ems.model.Admin;
import com.example.ems.model.Employee;
import com.example.ems.repository.AdminRepository;
import com.example.ems.repository.EmployeeRepository;

@RestController
@RequestMapping ("/auth")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class StatusController {

    private final EmployeeRepository employeeRepo;
    private final AdminRepository adminRepo; // if you have an Admin entity

    public StatusController(EmployeeRepository employeeRepo, AdminRepository adminRepo) {
        this.employeeRepo = employeeRepo;
        this.adminRepo = adminRepo;
    }

    @GetMapping("/admin_count")
    public Map<String, Object> adminCount() {
        long count = adminRepo.count();
        return Map.of("Status", true, "Result", List.of(Map.of("admin", count)));
    }

    @GetMapping("/employee_count")
    public Map<String, Object> employeeCount() {
        long count = employeeRepo.count();
        return Map.of("Status", true, "Result", List.of(Map.of("employee", count)));
    }

    @GetMapping("/salary_count")
    public Map<String, Object> salaryCount() {
        double total = employeeRepo.findAll().stream()
                .mapToDouble(Employee::getSalary)
                .sum();
        return Map.of("Status", true, "Result", List.of(Map.of("salaryOFEmp", total)));
    }

    @GetMapping("/admin_records")
    public Map<String, Object> adminRecords() {
        List<Admin> admins = adminRepo.findAll(); // Admin entity needed
        return Map.of("Status", true, "Result", admins);
    }
}
