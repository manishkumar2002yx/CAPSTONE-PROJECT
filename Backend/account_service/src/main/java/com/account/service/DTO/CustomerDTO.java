package com.account.service.DTO;

import java.time.LocalDate;

public class CustomerDTO {
	  
	    private Long customerId;  
	    private String name;      
	    private String email;    
	    private String phone;    
	    private String address;   
	    private String passwordHash; 
	    private LocalDate dateOfBirth;
	   
	    public CustomerDTO() {
	    }

	   
	    public CustomerDTO(Long customerId, String name, String email, String phone, String address,
				String passwordHash, LocalDate dateOfBirth) {
			super();
			this.customerId = customerId;
			this.name = name;
			this.email = email;
			this.phone = phone;
			this.address = address;
			this.passwordHash = passwordHash;
			this.dateOfBirth = dateOfBirth;
		}


		
	    public Long getCustomerId() {
	        return customerId;
	    }

	    public void setCustomerId(Long customerId) {
	        this.customerId = customerId;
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

	    public String getPhone() {
	        return phone;
	    }

	    public void setPhone(String phone) {
	        this.phone = phone;
	    }

	    public String getAddress() {
	        return address;
	    }

	    public void setAddress(String address) {
	        this.address = address;
	    }

	    public String getPasswordHash() {
	        return passwordHash;
	    }

	    public void setPasswordHash(String passwordHash) {
	        this.passwordHash = passwordHash;
	    }

		public LocalDate getDateOfBirth() {
			return dateOfBirth;
		}

		public void setDateOfBirth(LocalDate dateOfBirth) {
			this.dateOfBirth = dateOfBirth;
		}

	   
	}
