package com.fd.FDMicroservice.client;

import com.fd.FDMicroservice.FeignConfig;
import com.fd.FDMicroservice.dto.TransactionSummary;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@FeignClient(
	    name = "transactionService",
	    url = "${transaction.service.url}",
	    configuration = FeignConfig.class
	)
public interface TransactionClient {
    @GetMapping("/transactions/by-card")
    List<TransactionSummary> getTransactionsByCardBetween(
            @RequestParam("cardId") UUID cardId,
            @RequestParam("from") Instant from,
            @RequestParam("to") Instant to
    );
}
