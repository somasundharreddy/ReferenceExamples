package com.bookhere.junittest.service;

import java.util.List;

import com.bookhere.junittest.entity.Customer;


public interface CustomerService {

	Customer addCustomer(Customer customer);

	List<Customer> getAllCustomers();
	
	Customer getCustomerById(Long id);
	
	Customer getCustomerByEmail(String email);

}
