package com.checho.spring_app.service;

import java.util.List;
import java.util.Optional;

import com.checho.spring_app.entity.Product;

public interface ProductService {
    List<Product> getAll();
    Optional<Product> getById(Long id);
    List<Product> getByIdCategory(Long categoryId);
    Product save(Product product);
    void delete(Long id);
}
