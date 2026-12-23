package com.ims.customer.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequest {

	@NotBlank
	private String fullName;
	@NotBlank
	@Email
	private String email;
	@NotBlank
	@Pattern(regexp = "\\d{10}")
	private String phone;
	@Past
	private LocalDate dateOfBirth;
	@NotBlank
	private String address; 
}
