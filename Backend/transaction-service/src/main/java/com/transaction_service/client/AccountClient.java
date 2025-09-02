package com.transaction_service.client;

import com.transaction_service.config.FeignClientConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "account-service",
        url = "http://localhost:8082/api/accounts",
        configuration = FeignClientConfig.class
)
public interface AccountClient {

    @PostMapping("/debit")
    void debitAccount(@RequestParam("accountId") Long accountId,
                      @RequestParam("amount") Double amount);

    @PostMapping("/credit")
    void creditAccount(@RequestParam("accountId") Long accountId,
                       @RequestParam("amount") Double amount);
}
