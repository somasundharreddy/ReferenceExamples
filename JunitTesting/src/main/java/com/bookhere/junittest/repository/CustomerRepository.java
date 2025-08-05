package com.bookhere.junittest.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookhere.junittest.entity.Customer;


public interface CustomerRepository extends JpaRepository<Customer, Long> {
	Optional<Customer> findByEmail(String email);
}
