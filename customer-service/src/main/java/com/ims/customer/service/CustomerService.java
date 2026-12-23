package com.ims.customer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ims.customer.dto.CustomerRequest;
import com.ims.customer.dto.CustomerResponse;
import com.ims.customer.entity.Customer;
import com.ims.customer.exception.DuplicateResourceException;
import com.ims.customer.exception.ResourceNotFoundException;
import com.ims.customer.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

	
	private final CustomerRepository customerRepository;

	//Create a Customer
	public CustomerResponse createCustomer(CustomerRequest request) {
		if (customerRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email already exists: " + request.getEmail());
		}else if(customerRepository.existsByPhone(request.getPhone())){
			throw new DuplicateResourceException("Phone Number already exists: " + request.getPhone());
		}

		
		Customer customer = new Customer();
		customer.setFullName(request.getFullName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setDateOfBirth(request.getDateOfBirth());
		customer.setAddress(request.getAddress());
		
		Customer saved  = customerRepository.save(customer);
		return  mapToResponse(saved);
	}

	//getCustomer By Id	
	public CustomerResponse getCustomerById(Long id)
	{
		Customer customer = customerRepository.findById(id)
		                  .orElseThrow(()-> new ResourceNotFoundException("Customer Not Found with id: "+id));
		     
		return mapToResponse(customer);
	}
	
	//get all customer
	public List<CustomerResponse> getAllCustomers()
	{
		List<CustomerResponse> list = customerRepository.findAll()
		                  .stream()
		                  .map(this::mapToResponse).toList();
		return list;
	}
	
	//delete customer	
	public void deleteCustomer(Long id) {
		if(customerRepository.findById(id).isPresent()) {
			customerRepository.deleteById(id);
		}else {
			throw new ResourceNotFoundException("Customer Not Found with id: "+id);
		}
	}
	
	//update customer
	public CustomerResponse updateCustomer(Long id,CustomerRequest request) 
	{
		Customer customer = customerRepository.findById(id)
				                              .orElseThrow(()-> new ResourceNotFoundException("Customer Not Found with id: "+id));
		 
		if(!customer.getEmail().equals(request.getEmail())
				&& customerRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email already exists: " + request.getEmail());
		}
		 if (!customer.getPhone().equals(request.getPhone())
		            && customerRepository.existsByPhone(request.getPhone())) {
		        throw new DuplicateResourceException("Phone Number already exists: " + request.getPhone());
		    }
		customer.setFullName(request.getFullName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setDateOfBirth(request.getDateOfBirth());
		customer.setAddress(request.getAddress());
		Customer saved = customerRepository.save(customer);
		return mapToResponse(saved);
			
	}
	
	private CustomerResponse mapToResponse(Customer c) {
	    return new CustomerResponse(c.getId(), c.getFullName(), c.getEmail(),
	            c.getPhone(), c.getDateOfBirth(), c.getAddress(), c.getCreatedAt());
	}
	
}
