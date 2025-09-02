package com.transaction_service.impl;

import com.transaction_service.model.Transaction;
import com.transaction_service.model.TransactionType;
import com.transaction_service.repository.TransactionRepository;
import com.transaction_service.service.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public Transaction initiateTransaction(Long accountId, Long toAccountId, Double amount, TransactionType transactionType) {
        Transaction transaction = new Transaction();
        transaction.setAccountId(accountId);
        transaction.setToAccountId(toAccountId);
        transaction.setAmount(amount);
        transaction.setTransactionType(transactionType);
        transaction.setDate(LocalDateTime.now());
        transaction.setStatus("SUCCESS"); 

     

        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction getTransactionById(Long transactionId) {
        return transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found with ID: " + transactionId));
    }

    @Override
    public List<Transaction> getTransactionForUser(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }
}
