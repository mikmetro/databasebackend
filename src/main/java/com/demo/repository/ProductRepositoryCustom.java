package com.demo.repository;

import com.demo.entity.Product;

import java.util.List;

public interface ProductRepositoryCustom {

    List<Product> priceAtleast(double price);
    List<Product> priceAtmost(double price);
}
