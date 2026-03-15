package com.demo.controllers;

import com.demo.dto.OrderitemDto;
import com.demo.entity.Customer;
import com.demo.entity.Order;
import com.demo.entity.Orderitem;
import com.demo.entity.Product;
import com.demo.repository.CustomerRepository;
import com.demo.repository.OrderRepository;
import com.demo.repository.OrderitemRepository;
import com.demo.repository.ProductRepository;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/orderitem")
public class OrderitemController {
    private final OrderRepository orderRepository;
    private final OrderitemRepository orderitemRepository;
    private final ProductRepository productRepository;

    public OrderitemController(OrderRepository orderRepository, OrderitemRepository orderitemRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderitemRepository = orderitemRepository;
        this.productRepository = productRepository;
    }

    @PostMapping("/")
    public ResponseEntity<Orderitem> addOrderitem(@RequestBody OrderitemDto orderitem) {
        Optional<Order> ordero = orderRepository.findById(orderitem.getOrderId());
        if (ordero.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Order order = ordero.get();

        Optional<Product> producto = productRepository.findById(orderitem.getProductId());
        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Product product = producto.get();


        Orderitem o = orderitemRepository.save(new Orderitem(order, product, orderitem.getQuantity()));
        return ResponseEntity.ok(o);
    }
}
