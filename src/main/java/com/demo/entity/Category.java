package com.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "productcategories")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Category {
    @Id
    private Integer id;
    private String name;
    private String description;
    @OneToMany(cascade=CascadeType.ALL)
    @JoinColumn
    private List<Product> products;
}

