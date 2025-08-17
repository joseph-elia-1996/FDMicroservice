package com.fd.FDMicroservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraudCheckResponse {
    private boolean fraudulent;
    private String reason;
}
