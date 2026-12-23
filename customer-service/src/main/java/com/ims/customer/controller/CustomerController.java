package com.ims.customer.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ims.customer.dto.CustomerRequest;
import com.ims.customer.dto.CustomerResponse;
import com.ims.customer.service.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

   private final CustomerService customerService;
   
   //create customer
   @PostMapping
   public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequest request)
   {
	   CustomerResponse customer = customerService.createCustomer(request);
	  return ResponseEntity.status(HttpStatus.CREATED).body(customer);
   }
   
   //get customer by id
   @GetMapping("/{id}")
   public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id)
   {
	  CustomerResponse customer = customerService.getCustomerById(id);
	  return ResponseEntity.ok(customer);
   }
   
   //getAll customer
  @GetMapping
  public ResponseEntity<List<CustomerResponse>> getAllCustomer()
  {  
	   List<CustomerResponse> allCustomers = customerService.getAllCustomers();
	   return ResponseEntity.ok(allCustomers);
  }
   
   //delete customer
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCustomer(@PathVariable Long id)
  {
	 customerService.deleteCustomer(id);
	 return ResponseEntity.noContent().build();
  }
   
   //update customer
  @PutMapping("/{id}")
  public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long id,@Valid @RequestBody CustomerRequest request)
  {
	  CustomerResponse updatedCustomer = customerService.updateCustomer(id, request);
	  return ResponseEntity.ok(updatedCustomer);
  }
   
   
   
   
   
   
   
   
   
}
