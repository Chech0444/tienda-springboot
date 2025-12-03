package com.checho.spring_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.checho.spring_app.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

    List<Product> findByCategoryId(Long categoryId);
}
