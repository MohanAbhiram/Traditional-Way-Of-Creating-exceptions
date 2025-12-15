package com.example.traditionalwayofexceptionhandling.Service;

import com.example.traditionalwayofexceptionhandling.Entity.Product;
import com.example.traditionalwayofexceptionhandling.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product){
        return productRepository.save(product);
    }
    public Optional<Product> getProductById(Integer id){
        return productRepository.findById(id);
    }

}
