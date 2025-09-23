package com.example.ems.controller;

import com.example.ems.model.Category;
import com.example.ems.repository.CategoryRepository;
import com.example.ems.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final CategoryRepository categoryRepository;

    public AuthController(AuthService authService, CategoryRepository categoryRepository) {
        this.authService = authService;
        this.categoryRepository = categoryRepository;
    }

    @PostMapping("/adminlogin")
    public ResponseEntity<Map<String, Object>> adminLogin(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(authService.adminLogin(body.get("email"), body.get("password")));
    }

    @GetMapping("/category")
    public ResponseEntity<Map<String, Object>> listCategories() {
        List<Category> categories = categoryRepository.findAll();
        Map<String, Object> resp = new HashMap<>();
        resp.put("Status", true);
        resp.put("Result", categories);
        return ResponseEntity.ok(resp);
    }
}



