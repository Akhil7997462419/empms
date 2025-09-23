package com.example.ems.controller;

import com.example.ems.model.Category;
import com.example.ems.repository.CategoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class CategoryAdminController {

    private final CategoryRepository categoryRepository;

    public CategoryAdminController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @PostMapping("/add_category")
    public ResponseEntity<Map<String, Object>> addCategory(@RequestBody Map<String, String> body) {
        String name = body.get("category");
        if (name == null || name.trim().isEmpty()) {
            Map<String, Object> resp = new HashMap<>();
            resp.put("Status", false);
            resp.put("Error", "Category name is required");
            return ResponseEntity.badRequest().body(resp);
        }
        Category c = new Category();
        c.setName(name);
        categoryRepository.save(c);
        Map<String, Object> resp = new HashMap<>();
        resp.put("Status", true);
        return ResponseEntity.ok(resp);
    }
}



