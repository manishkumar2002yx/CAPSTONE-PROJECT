package com.transaction_service.controller;

import com.transaction_service.dto.CreateTransactionRequest;
import com.transaction_service.dto.TransactionResponse;
import com.transaction_service.model.Transaction;
import com.transaction_service.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transfers")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public TransactionResponse initiateTransaction(@RequestBody CreateTransactionRequest request) {
        Transaction transaction = transactionService.initiateTransaction(
                request.getAccountId(),
                request.getToAccountId(),
                request.getAmount(),
                request.getTransactionType()
        );

        return mapToResponse(transaction);
    }

    @GetMapping("/{id}")
    public TransactionResponse getTransactionById(@PathVariable Long id) {
        Transaction transaction = transactionService.getTransactionById(id);
        return mapToResponse(transaction);
    }

    @GetMapping
    public List<TransactionResponse> getTransactionsForAccount(@RequestParam Long accountId) {
        return transactionService.getTransactionForUser(accountId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private TransactionResponse mapToResponse(Transaction transaction) {
        TransactionResponse response = new TransactionResponse();
        response.setTransactionId(transaction.getTransactionId());
        response.setAmount(transaction.getAmount());
        response.setTransactionType(transaction.getTransactionType());
        response.setDate(transaction.getDate());
        response.setStatus(transaction.getStatus());
        response.setAccountId(transaction.getAccountId());
        response.setToAccountId(transaction.getToAccountId());
        return response;
    }
}
