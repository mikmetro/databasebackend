package com.demo.repository;

import com.demo.entity.Customeraddress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Customeraddress, Integer> {

}
