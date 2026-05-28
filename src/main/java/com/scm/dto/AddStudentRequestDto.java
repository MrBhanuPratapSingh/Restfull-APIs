package com.scm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//import lombok.Data;

//@Data
public class AddStudentRequestDto {
	@NotBlank(message = "Name is required")
	@Size(min = 2, max = 7, message = "Name must be between 2 and 7 characters")
	private String name;
	@Email
	@NotBlank(message = "Email is required")
    private String email;
    public AddStudentRequestDto() {
    }

   
	    public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
		
}
