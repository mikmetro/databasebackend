package com.demo.controllers;

import com.demo.dto.ProductDto;
import com.demo.entity.Product;
import com.demo.repository.ProductRepository;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository ) {
        this.productRepository = productRepository;
    }

    @PostMapping("/")
    public ResponseEntity<Product> createProduct(@RequestBody ProductDto product) {
        System.out.println(product.getName());
        Product p = productRepository.save(new Product(product.getName(), product.getDescription(), product.getPrice(), product.getStockQuantity(), product.getCategoryId(), product.getSupplierId()));
        return ResponseEntity.ok(p);
    }

    @GetMapping("/{searchterm}")
    public ResponseEntity<List<Product>> getProductsByName(@PathVariable String searchterm) {
        return ResponseEntity.ok(productRepository.findByName(searchterm));
    }

    @GetMapping("/price/atleast/{price}")
    public ResponseEntity<List<Product>> getProductsWherePriceAtleast(@PathVariable double price) {
        return ResponseEntity.ok(productRepository.priceAtleast(price));
    }

    @GetMapping("/price/atmost/{price}")
    public ResponseEntity<List<Product>> getProductsWherePriceAtmost(@PathVariable double price) {
        return ResponseEntity.ok(productRepository.priceAtmost(price));
    }
}
