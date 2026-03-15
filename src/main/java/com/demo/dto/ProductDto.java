package com.demo.dto;

public class ProductDto {
    private String name;
    private String description;
    private Double price;
    private Integer stockQuantity;
    private Integer categoryId;
    private Integer supplierId;

    public ProductDto() {}

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Double getPrice() { return price; }
    public Integer getStockQuantity() { return stockQuantity; }
    public Integer getCategoryId() { return categoryId; }
    public Integer getSupplierId() { return supplierId; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(Double price) { this.price = price; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public void setSupplierId(Integer supplierId) { this.supplierId = supplierId; }
}