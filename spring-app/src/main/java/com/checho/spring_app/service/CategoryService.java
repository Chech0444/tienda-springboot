package com.checho.spring_app.service;

import java.util.List;

import com.checho.spring_app.entity.Category;

public interface CategoryService {
    Category save(Category category);
    List<Category> getAll();
}
