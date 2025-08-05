package com.ecommerce.amazonrdsservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.amazonrdsservice.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
