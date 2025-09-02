package com.account.service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.account.service.DTO.TransactionDTO;
import com.account.service.client.TransactionFeignClient;
import com.account.service.model.Account;
import com.account.service.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionFeignClient transactionFeignClient; 
    
    @Value("${security.jwt.token-prefix}")
    private String tokenPrefix;
    
    @GetMapping
    public List<Account> getAllAccountsForUser(@RequestParam("customerId") Long customerId) {
        return accountService.getAccountsByCustomerId(customerId);
    }

   
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }
 
    @GetMapping("/{id}/statements")
    public List<TransactionDTO> getAccountStatements(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        // Extract the token from the Authorization header
        String token = authHeader.replace(tokenPrefix, "").trim();
        return transactionFeignClient.getAccountStatements("Bearer " + token, id);
    }
   
}
