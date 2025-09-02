package com.account.service.service;

import java.util.List;

import com.account.service.DTO.TransactionDTO;
import com.account.service.model.Account;

public interface AccountService {

    List<Account> getAccountsByCustomerId(Long customerId);

    Account getAccountById(Long accountId);

    List<TransactionDTO> getAccountTransactions(Long accountId, String authHeader);
}
