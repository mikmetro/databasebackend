package com.demo.controllers;

import com.demo.dto.CustomerDto;
import com.demo.dto.ProductDto;
import com.demo.entity.Customer;
import com.demo.entity.Product;
import com.demo.repository.CustomerRepository;
import com.demo.repository.ProductRepository;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository ) {
        this.customerRepository = customerRepository;
    }

    @PostMapping("/")
    public ResponseEntity<Customer> createCustomer(@RequestBody CustomerDto customer) {
        Customer p = customerRepository.save(new Customer(customer.getFirstName(), customer.getLastName(), customer.getEmail(), customer.getPhone()));
        return ResponseEntity.ok(p);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Customer>> getCustomer(@PathVariable Integer id) {
        return ResponseEntity.ok(customerRepository.findById(id));
    }
}
