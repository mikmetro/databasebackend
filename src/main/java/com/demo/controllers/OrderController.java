package com.demo.controllers;

import com.demo.dto.OrderDto;
import com.demo.entity.Customer;
import com.demo.entity.Customeraddress;
import com.demo.entity.Order;
import com.demo.repository.AddressRepository;
import com.demo.repository.CustomerRepository;
import com.demo.repository.OrderRepository;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;

    public OrderController(OrderRepository orderRepository, CustomerRepository customerRepository, AddressRepository addressRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.addressRepository = addressRepository;
    }

    @PostMapping("/")
    public ResponseEntity<Order> createOrder(@RequestBody OrderDto order) {
        Optional<Customer> customer = customerRepository.findById(order.getCustomerId());
        if (customer.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Customer c = customer.get();

        Optional<Customeraddress> address = addressRepository.findById(order.getShippingAddressId());
        if (address.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Customeraddress a = address.get();

        Order p = orderRepository.save(new Order(c, a));
        return ResponseEntity.ok(p);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Order>> findOrder(@PathVariable Integer id) {
        return ResponseEntity.ok(orderRepository.findById(id));
    }
}
