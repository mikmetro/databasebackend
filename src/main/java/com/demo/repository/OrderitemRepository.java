package com.demo.repository;

import com.demo.entity.Orderitem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderitemRepository extends JpaRepository<Orderitem, Integer> {
}
