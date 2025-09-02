package com.transaction_service.feignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.transaction_service.config.FeignClientConfig;
import com.transaction_service.dto.AccountDTO;

@FeignClient(name = "account-service",configuration = FeignClientConfig.class)
public interface AccountClient {
	
	 @GetMapping("/api/accounts/{id}")
	    AccountDTO getAccountById(@PathVariable Long id);
	

	 @PostMapping("/api/accounts/debit")
	    void debitAccount(@RequestParam Long accountId, @RequestParam Double amount);

	    @PostMapping("/api/accounts/credit")
	    void creditAccount(@RequestParam Long accountId, @RequestParam Double amount);
}
