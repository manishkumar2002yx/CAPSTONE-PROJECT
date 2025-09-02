package com.account.service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.account.service.DTO.CustomerDTO;

@FeignClient(name = "customer-service", url = "http://localhost:8082") 
public interface CustomerFeignClient {


    @GetMapping("/api/customers/{customerId}")
    CustomerDTO getCustomerById(@PathVariable("customerId") Long customerId);
}
