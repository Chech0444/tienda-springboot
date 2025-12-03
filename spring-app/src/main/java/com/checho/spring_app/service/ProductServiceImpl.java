package com.checho.spring_app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.checho.spring_app.entity.Product;
import com.checho.spring_app.repository.CategoryRepository;
import com.checho.spring_app.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Product> getAll(){
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getById(Long id){
        return productRepository.findById(id);
    }

    @Override
    public Product save(Product product){
        if(product.getId() != null && !productRepository.existsById(product.getId())){
            throw new RuntimeException("El producto no existe, no se puede actualizar");
        }
        return productRepository.save(product);
    }

    @Override
    public void delete(Long id){
        if(!productRepository.existsById(id)){
            throw new RuntimeException("El producto con el id "+id+" no existe.");
        }
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> getByIdCategory(Long id){
        if(!categoryRepository.existsById(id)){
            throw new RuntimeException("La categoria no existe");
        }
        return productRepository.findByCategoryId(id);
    }
}
