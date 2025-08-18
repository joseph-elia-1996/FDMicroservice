package com.fd.FDMicroservice.controller;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fd.FDMicroservice.client.TransactionClient;
import com.fd.FDMicroservice.dto.FraudCheckRequest;
import com.fd.FDMicroservice.dto.FraudCheckResponse;
import com.fd.FDMicroservice.dto.TransactionSummary;
import com.fd.FDMicroservice.model.FraudCheck;
import com.fd.FDMicroservice.repository.FraudCheckRepository;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

@RestController
@RequestMapping("/fraud")
public class FraudController {

    @Autowired
    private FraudCheckRepository fraudRepository;

    @Autowired
    private TransactionClient transactionClient;

    
    @Operation(
    	    summary = "Check for fraudulent transaction",
    	    description = "Validates a transaction against fraud rules such as transaction amount limits and transaction frequency within a defined time interval.",
    	    responses = {
    	        @ApiResponse(responseCode = "200", description = "Fraud check performed successfully",
    	            content = @Content(mediaType = "application/json", 
    	                               schema = @Schema(implementation = FraudCheckResponse.class))),
    	        @ApiResponse(responseCode = "400", description = "Invalid request",
    	            content = @Content)
    	    }
    	)
    @PostMapping("/check")
    public FraudCheckResponse check(@RequestBody FraudCheckRequest req) {
    	// load last fraud check
    	Optional<FraudCheck> fraudOpt = fraudRepository.findAll().stream().findFirst();

    	FraudCheck fc;
    	if (fraudOpt.isEmpty()) {
    		// create new one if empty
    	    fc = fraudRepository.save(
    	            FraudCheck.builder()
    	                    .fraudLimit(new BigDecimal("10000"))
    	                    .timeInterval(Duration.ofHours(1))
    	                    .build()
    	    );
    	} else {
    	    fc = fraudOpt.get();
    	}

        // check amount
        if (req.getTransactionAmount().compareTo(fc.getFraudLimit()) > 0) {
            return new FraudCheckResponse(true, "Amount exceeds " + fc.getFraudLimit());
        }

        // check frequency
        Instant now = Instant.now();
        Instant from = now.minus(fc.getTimeInterval());
        List<TransactionSummary> recent = transactionClient.getTransactionsByCardBetween(
                req.getCardId(), from, now);

        if (recent.size() >= 8) {
            return new FraudCheckResponse(true, "More than 8 transactions in last " +
            		fc.getTimeInterval().toHours() + " hour(s)");
        }

        return new FraudCheckResponse(false, "Approved");
    }
}

