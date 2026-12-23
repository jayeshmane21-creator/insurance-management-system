package com.ims.customer.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {

	private Long id;
	private String fullName;
	private String email;
	private String phone;
	private LocalDate dateOfBirth;
	private String address; 
	private LocalDateTime createdAt;
	
}
