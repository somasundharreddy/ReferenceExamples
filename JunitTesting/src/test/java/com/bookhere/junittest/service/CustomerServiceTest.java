package com.bookhere.junittest.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.bookhere.junittest.entity.Customer;
import com.bookhere.junittest.repository.CustomerRepository;

@SpringBootTest
@ExtendWith({MockitoExtension.class})
public class CustomerServiceTest {

	@Mock
	private CustomerRepository customerRepo;
	@InjectMocks
	private CustomerServiceImpl customerService;
	
	@Test
	public void testAddCustomer() {
		Customer c1=new Customer();
		c1.setName("Rajesh");
		c1.setEmail("raj@gmail.com");
		c1.setId(1L);
		
		Customer c2=new Customer();
		c2.setName("Rajesh");
		c2.setEmail("raj@gmail.com");
		
		when(customerRepo.save(any(Customer.class))).thenReturn(c1);
		Customer customer=customerService.addCustomer(c2);
		assertNotNull(customer);
		assertEquals(1L, customer.getId());
	}
	@Test
	public void testGetAllCustomers() {
		List<Customer> customers=List.of(new Customer(2L,"name2","2@gmail.com"),new Customer(3L,"name2","2@gmail.com"));
		when(customerRepo.findAll()).thenReturn(customers);
		List<Customer> savedCustomers=customerService.getAllCustomers();
		assertEquals(2, savedCustomers.size());
		assertNotEquals(savedCustomers.get(0).getId(), savedCustomers.get(1).getId());
	}
	@Test
    void testGetCustomerById() {
        Customer customer = new Customer(1L, "Alice", "alice@example.com");

        when(customerRepo.findById(1L)).thenReturn(Optional.of(customer));

        Customer result = customerService.getCustomerById(1L);

        assertNotNull(result);
        assertEquals("Alice", result.getName());
	}
	@Test
	void testGetCustomerByEmail() {
	    Customer customer = new Customer(1L, "Bob", "bob@example.com");

	    when(customerRepo.findByEmail("bob@example.com")).thenReturn(Optional.of(customer));

	    Customer result = customerService.getCustomerByEmail("bob@example.com");

	    assertEquals("Bob", result.getName());
	}
	
	@Test
	void testPrivateFormatCustomerName() throws Exception {
	    Customer customer = new Customer(1L, "charlie", "charlie@example.com");

	    Method privateMethod = CustomerServiceImpl.class.getDeclaredMethod("formatCustomerName", Customer.class);
	    privateMethod.setAccessible(true);

	    String result = (String) privateMethod.invoke(customerService, customer);

	    assertEquals("CHARLIE", result);
	}
}
