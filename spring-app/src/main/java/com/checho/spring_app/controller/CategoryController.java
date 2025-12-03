package com.checho.spring_app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.checho.spring_app.entity.Category;
import com.checho.spring_app.service.CategoryServiceImpl;

@RestController
@RequestMapping("/api/v3/product/category")
public class CategoryController {
    private final CategoryServiceImpl categoryServiceImpl;
    public CategoryController(CategoryServiceImpl categoryServiceImpl){
        this.categoryServiceImpl = categoryServiceImpl;
    }

    @GetMapping("")
    public ResponseEntity<List<Category>> mostrarTodas(){
        return ResponseEntity.ok(categoryServiceImpl.getAll());
    }

    @PostMapping("")
    public ResponseEntity<Category> guardar(@RequestBody Category category){
        return ResponseEntity.status(201).body(categoryServiceImpl.save(category));
    }
}
