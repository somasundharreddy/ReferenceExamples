package com.ecommerce.amazonrdsservice.service;

import java.util.List;

import com.ecommerce.amazonrdsservice.entity.Customer;

public interface CustomerService {

	Customer addCustomer(Customer customer);

	List<Customer> getAllCustomers();

}
