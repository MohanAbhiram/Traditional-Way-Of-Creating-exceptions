package com.example.traditionalwayofexceptionhandling.Repository;

import com.example.traditionalwayofexceptionhandling.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
}
