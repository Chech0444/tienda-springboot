package com.checho.spring_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.checho.spring_app.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}
