package com.ecommerce.amazonrdsservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazonrdsservice.entity.Customer;
import com.ecommerce.amazonrdsservice.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository customerRepo;
	
	
	public Customer addCustomer(Customer customer) {
	return	customerRepo.save(customer);
	}
	
	public List<Customer> getAllCustomers(){
		return customerRepo.findAll();
	}
}
