package com.fd.FDMicroservice.dto;

import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionSummary {
    private UUID id;
    private UUID cardId;
    private Instant transactionDate;
}
