package com.demo.repository;

import com.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer>, ProductRepositoryCustom {
    @Query("SELECT p FROM Product p WHERE p.name LIKE :searchterm%")
    List<Product> findByName(@Param("searchterm") String name);
}
