package com.rehnuma.backend.pennywise.controllers;

import com.rehnuma.backend.pennywise.dto.CategoryDTO;
import com.rehnuma.backend.pennywise.model.Category;
import com.rehnuma.backend.pennywise.services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryDTO>> getAllCategories() {
        List<CategoryDTO> categories =  categoryService.findAll();
        return ResponseEntity.ok(categories);
    }

    @PostMapping("/create")
    public ResponseEntity<CategoryDTO> save(@RequestBody @Valid Category category) {
        CategoryDTO saved = categoryService.save(category);
        return ResponseEntity.ok().body(saved);
    }
}
