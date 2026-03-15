package com.demo.dto;

import com.demo.entity.Order;
import com.demo.entity.Product;

import java.math.BigDecimal;

public class OrderitemDto {
    private Integer orderId;
    private Integer productId;
    private Integer quantity;


    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }


    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }
}
