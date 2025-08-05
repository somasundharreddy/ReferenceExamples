package com.bookhere.junittest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookhere.junittest.entity.Customer;
import com.bookhere.junittest.repository.CustomerRepository;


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
	
	public Customer getCustomerById(Long id) {
        return customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Customer getCustomerByEmail(String email) {
        return customerRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));
    }

    // Private method for demo
    private String formatCustomerName(Customer customer) {
        return customer.getName().toUpperCase();
    }
}
