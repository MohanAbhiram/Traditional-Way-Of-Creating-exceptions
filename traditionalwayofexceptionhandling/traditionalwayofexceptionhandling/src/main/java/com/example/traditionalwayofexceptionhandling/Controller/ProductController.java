package com.example.traditionalwayofexceptionhandling.Controller;

import com.example.traditionalwayofexceptionhandling.Entity.ErrorResponse;
import com.example.traditionalwayofexceptionhandling.Entity.Product;
import com.example.traditionalwayofexceptionhandling.Exception.ProductNotFoundException;
import com.example.traditionalwayofexceptionhandling.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;


@RestController
@RequestMapping("/product/v1")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product createdProduct = productService.addProduct(product);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }
    @GetMapping("/getProductById/{productId}")
    public ResponseEntity<?> getProductById(@PathVariable("productId") Integer id) {
        try{
            Product productById = productService.getProductById(id).
                    orElseThrow(()->new ProductNotFoundException("Product not found with ID "+id));
            return ResponseEntity.ok(productById);
        }
        catch (ProductNotFoundException e){
            ErrorResponse productNotFoundWithId = new ErrorResponse(LocalDateTime.now(), e.getMessage(), "Product not found with ID");
            return new ResponseEntity<>(productNotFoundWithId,HttpStatus.NOT_FOUND);
        }
    }
}
