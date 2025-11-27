package com.example.ems.controller;

import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/employee")
public class EmployeeSelfController {

    private final AuthService authService;
    private final EmployeeRepository employeeRepository;

    public EmployeeSelfController(AuthService authService, EmployeeRepository employeeRepository) {
        this.authService = authService;
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/employee_login")
    public ResponseEntity<Map<String, Object>> employeeLogin(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(authService.employeeLogin(body.get("email"), body.get("password")));
    }
    
    

    @GetMapping("/detail/{id}")
    public ResponseEntity<List<Map<String, Object>>> detail(@PathVariable Long id) {
        Optional<Employee> empOpt = employeeRepository.findById(id);
        if (empOpt.isEmpty()) {
            return ResponseEntity.ok(List.of());
        }
        Employee e = empOpt.get();
        Map<String, Object> dto = new HashMap<>();
        dto.put("id", e.getId());
        dto.put("name", e.getName());
        dto.put("email", e.getEmail());
        dto.put("salary", e.getSalary());
        dto.put("image", e.getImage());
        return ResponseEntity.ok(List.of(dto));
    }

    @GetMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout() {
        Map<String, Object> resp = new HashMap<>();
        resp.put("Status", true);
        return ResponseEntity.ok(resp);
    }
}








