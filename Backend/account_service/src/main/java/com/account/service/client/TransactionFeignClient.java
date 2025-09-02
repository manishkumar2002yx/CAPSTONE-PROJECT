package com.account.service.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.account.service.DTO.TransactionDTO;

@FeignClient(name = "transaction-service", url = "http://localhost:8082")
public interface TransactionFeignClient {

    @GetMapping("/api/accounts/{id}/transactions")
    List<TransactionDTO> getTransactions(@RequestHeader("Authorization") String token, @PathVariable Long id);

    @GetMapping("/api/accounts/{id}/statements")
    List<TransactionDTO> getAccountStatements(@RequestHeader("Authorization") String token, @PathVariable Long id);
}
