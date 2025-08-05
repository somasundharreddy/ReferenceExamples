package com.bookhere.junittest.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.bookhere.junittest.entity.Customer;
import com.bookhere.junittest.service.CustomerService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(controllers = CustomerController.class)
public class CustomerControllerTest {
	@MockBean
    private CustomerService customerService;
	@Autowired
	private MockMvc mockMvc;
	
	private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void testGetCustomerById() throws Exception {
        Customer customer = new Customer(1L, "Alice", "alice@example.com");

        when(customerService.getCustomerById(1L)).thenReturn(customer);

        mockMvc.perform(get("/customer/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Alice"))
                .andExpect(jsonPath("$.email").value("alice@example.com"));
    }
    
    @Test
    void testGetCustomerByEmail() throws Exception {
        Customer customer = new Customer(2L, "Bob", "bob@example.com");

        when(customerService.getCustomerByEmail("bob@example.com")).thenReturn(customer);

        mockMvc.perform(get("/customer/email")
                .param("email", "bob@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2L))
                .andExpect(jsonPath("$.name").value("Bob"))
                .andExpect(jsonPath("$.email").value("bob@example.com"));
    }
	
	@Test
	public void testAddCustomer() throws Exception {
		Customer c1=new Customer();
		c1.setName("Rajesh");
		c1.setEmail("raj@gmail.com");
		c1.setId(1L);
		
		Customer c2=new Customer();
		c2.setName("Rajesh");
		c2.setEmail("raj@gmail.com");
		
		when(customerService.addCustomer(any(Customer.class))).thenReturn(c1);
		mockMvc.perform(post("/customer/add")
		                      .contentType(MediaType.APPLICATION_JSON)
		                      .content(
		                    		  """
		                              {
		                                  "name": "Rajesh",
		                                  "email": "raj@gmail.com"
		                              }
                                     """	  
		                    		  ))
		                      .andExpect(status().isCreated())
		                      .andExpect(jsonPath("$.name").value("Rajesh"))
		                      .andExpect(jsonPath("$.id").value(1L));	
	}
	
	@Test
	public void testGetAllCustmers() throws Exception {
		List<Customer> customers=List.of(new Customer(2L,"name2","2@gmail.com"),new Customer(3L,"name2","2@gmail.com"));
		when(customerService.getAllCustomers()).thenReturn(customers);
		mockMvc.perform(get("/customer/getAll"))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.size()").value(2));
	}
}
