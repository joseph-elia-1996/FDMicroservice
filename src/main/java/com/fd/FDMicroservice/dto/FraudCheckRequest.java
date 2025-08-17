package com.fd.FDMicroservice.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraudCheckRequest {
    private UUID cardId;
    private BigDecimal transactionAmount;
    private Instant transactionDate;
}
