package com.transaction_service.service;

import com.transaction_service.model.Transaction;
import com.transaction_service.model.TransactionType;

import java.util.List;

public interface TransactionService {

    Transaction initiateTransaction(Long accountId, Long toAccountId, Double amount, TransactionType transactionType);

    Transaction getTransactionById(Long transactionId);

    List<Transaction> getTransactionForUser(Long accountId);
}
