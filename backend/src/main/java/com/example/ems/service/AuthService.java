package com.example.ems.service;

import com.example.ems.model.Admin;
import com.example.ems.model.Employee;
import com.example.ems.repository.AdminRepository;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {
    private final AdminRepository adminRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(AdminRepository adminRepository, EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.adminRepository = adminRepository;
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public Map<String, Object> adminLogin(String email, String password) {
        Optional<Admin> adminOpt = adminRepository.findByEmail(email);
        Map<String, Object> resp = new HashMap<>();
        if (adminOpt.isEmpty() || !passwordEncoder.matches(password, adminOpt.get().getPassword())) {
            resp.put("loginStatus", false);
            resp.put("Error", "Invalid credentials");
            return resp;
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", "ADMIN");
        String token = jwtService.generateToken(email, claims);
        resp.put("loginStatus", true);
        resp.put("token", token);
        return resp;
    }

    public Map<String, Object> employeeLogin(String email, String password) {
        Optional<Employee> empOpt = employeeRepository.findByEmail(email);
        Map<String, Object> resp = new HashMap<>();
        if (empOpt.isEmpty() || !passwordEncoder.matches(password, empOpt.get().getPassword())) {
            resp.put("loginStatus", false);
            resp.put("Error", "Invalid credentials");
            return resp;
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", "EMPLOYEE");
        claims.put("id", empOpt.get().getId());
        String token = jwtService.generateToken(email, claims);
        resp.put("loginStatus", true);
        resp.put("token", token);
        resp.put("id", empOpt.get().getId());
        return resp;
    }
}




