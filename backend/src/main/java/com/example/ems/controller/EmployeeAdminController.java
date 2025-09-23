package com.example.ems.controller;

import com.example.ems.model.Category;
import com.example.ems.model.Employee;
import com.example.ems.repository.CategoryRepository;
import com.example.ems.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class EmployeeAdminController {
    private static final String UPLOAD_DIR = "uploads";

    private final EmployeeRepository employeeRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeAdminController(EmployeeRepository employeeRepository, CategoryRepository categoryRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.categoryRepository = categoryRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/employee")
    public ResponseEntity<Map<String, Object>> listEmployees() {
        List<Employee> list = employeeRepository.findAll();
        Map<String, Object> resp = new HashMap<>();
        resp.put("Status", true);
        resp.put("Result", list);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<Map<String, Object>> getEmployee(@PathVariable Long id) {
        Optional<Employee> emp = employeeRepository.findById(id);
        Map<String, Object> resp = new HashMap<>();
        if (emp.isEmpty()) {
            resp.put("Status", false);
            resp.put("Error", "Not found");
            return ResponseEntity.ok(resp);
        }
        resp.put("Status", true);
        resp.put("Result", List.of(emp.get()));
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/add_employee")
    public ResponseEntity<Map<String, Object>> addEmployee(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String salary,
            @RequestParam("category_id") String categoryId,
            @RequestParam(required = false, name = "image") MultipartFile image
    ) throws IOException {
        Map<String, Object> resp = new HashMap<>();
        
        try {
            // Validate required fields
            if (name == null || name.trim().isEmpty()) {
                resp.put("Status", false);
                resp.put("Error", "Name is required");
                return ResponseEntity.badRequest().body(resp);
            }
            if (email == null || email.trim().isEmpty()) {
                resp.put("Status", false);
                resp.put("Error", "Email is required");
                return ResponseEntity.badRequest().body(resp);
            }
            if (password == null || password.trim().isEmpty()) {
                resp.put("Status", false);
                resp.put("Error", "Password is required");
                return ResponseEntity.badRequest().body(resp);
            }
            if (categoryId == null || categoryId.trim().isEmpty()) {
                resp.put("Status", false);
                resp.put("Error", "Category is required");
                return ResponseEntity.badRequest().body(resp);
            }
            
            Employee emp = new Employee();
            emp.setName(name);
            emp.setEmail(email);
            emp.setPassword(passwordEncoder.encode(password));
            emp.setAddress(address);
            
            // Convert salary to Double if provided
            if (salary != null && !salary.trim().isEmpty()) {
                try {
                    emp.setSalary(Double.parseDouble(salary));
                } catch (NumberFormatException e) {
                    resp.put("Status", false);
                    resp.put("Error", "Invalid salary format");
                    return ResponseEntity.badRequest().body(resp);
                }
            }
            
            if (image != null && !image.isEmpty()) {
                Files.createDirectories(Paths.get(UPLOAD_DIR));
                String filename = System.currentTimeMillis() + "_" + StringUtils.cleanPath(image.getOriginalFilename());
                Path dest = Paths.get(UPLOAD_DIR).resolve(filename);
                Files.copy(image.getInputStream(), dest);
                emp.setImage(filename);
            }
            
            // Find category
            Long catId = Long.parseLong(categoryId);
            Category cat = categoryRepository.findById(catId).orElse(null);
            if (cat == null) {
                resp.put("Status", false);
                resp.put("Error", "Category not found");
                return ResponseEntity.badRequest().body(resp);
            }
            emp.setCategory(cat);
            
            employeeRepository.save(emp);
            resp.put("Status", true);
            return ResponseEntity.ok(resp);
            
        } catch (Exception e) {
            resp.put("Status", false);
            resp.put("Error", "Server error: " + e.getMessage());
            return ResponseEntity.badRequest().body(resp);
        }
    }

    @PutMapping("/edit_employee/{id}")
    public ResponseEntity<Map<String, Object>> editEmployee(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Optional<Employee> empOpt = employeeRepository.findById(id);
        Map<String, Object> resp = new HashMap<>();
        if (empOpt.isEmpty()) {
            resp.put("Status", false);
            resp.put("Error", "Not found");
            return ResponseEntity.ok(resp);
        }
        Employee emp = empOpt.get();
        emp.setName((String) body.getOrDefault("name", emp.getName()));
        emp.setEmail((String) body.getOrDefault("email", emp.getEmail()));
        emp.setAddress((String) body.getOrDefault("address", emp.getAddress()));
        if (body.get("salary") != null) {
            emp.setSalary(Double.valueOf(body.get("salary").toString()));
        }
        if (body.get("category_id") != null) {
            Long categoryId = Long.valueOf(body.get("category_id").toString());
            categoryRepository.findById(categoryId).ifPresent(emp::setCategory);
        }
        employeeRepository.save(emp);
        resp.put("Status", true);
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/delete_employee/{id}")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@PathVariable Long id) {
        Map<String, Object> resp = new HashMap<>();
        if (!employeeRepository.existsById(id)) {
            resp.put("Status", false);
            resp.put("Error", "Not found");
            return ResponseEntity.ok(resp);
        }
        employeeRepository.deleteById(id);
        resp.put("Status", true);
        return ResponseEntity.ok(resp);
    }
}


