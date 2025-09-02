package com.user_authentication.DTO;

public class UserResponse {
	
	   private Long id;
	   
	   private String fullName;
	   
	   private String email;
	   
	   private String phone;
	   
	   private boolean verified;
	   
	   private Boolean mfaEnabled; 
	   
	   
	   public Boolean getMfaEnabled() {
		return mfaEnabled;
	}
	   public void setMfaEnabled(Boolean mfaEnabled) {
		   this.mfaEnabled = mfaEnabled;
	   }
	   public Long getId() {
		   return id;
		   
	   }
	   public void setId(Long id) {
		   this.id = id;
	   }
	   public String getFullName() {
		   return fullName;
	   }
	   public void setFullName(String fullName) {
		   this.fullName = fullName;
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
	   public boolean isVerified() {
		   return verified;
	   }
	   public void setVerified(boolean verified) {
		   this.verified = verified;
	   }
	   
	   

}
