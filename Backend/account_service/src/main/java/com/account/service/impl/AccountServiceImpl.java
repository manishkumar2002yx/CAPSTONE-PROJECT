package com.account.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.account.service.DTO.TransactionDTO;
import com.account.service.client.TransactionFeignClient;
import com.account.service.model.Account;
import com.account.service.repository.AccountRepository;
import com.account.service.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionFeignClient transactionFeignClient;

    @Override
    public List<Account> getAccountsByCustomerId(Long customerId) {
        return accountRepository.findByCustomerId(customerId);
    }

    @Override
    public Account getAccountById(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Override
    public List<TransactionDTO> getAccountTransactions(Long accountId, String authHeader) {
        // Extract the token from Authorization header (Bearer <token>)
        String token = authHeader.replace("Bearer ", "").trim();

        // Call the Feign client with the token and accountId
        return transactionFeignClient.getTransactions("Bearer " + token, accountId);
    }
}
