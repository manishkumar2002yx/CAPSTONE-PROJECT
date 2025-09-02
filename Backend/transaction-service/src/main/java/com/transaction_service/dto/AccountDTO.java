
package com.transaction_service.dto;

public class AccountDTO {
    private Long accountId;
    private String accountType;
    private Double accountBalance;
    private Long userId;
    private Boolean active;

    public AccountDTO() {}

    public AccountDTO(Long accountId, String accountType, Double accountBalance, Long userId, Boolean active) {
        this.accountId = accountId;
        this.accountType = accountType;
        this.accountBalance = accountBalance;
        this.userId = userId;
        this.active = active;
    }

	public Long getAccountId() {
		return accountId;
	}

	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public Double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(Double accountBalance) {
		this.accountBalance = accountBalance;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

  
   
}
