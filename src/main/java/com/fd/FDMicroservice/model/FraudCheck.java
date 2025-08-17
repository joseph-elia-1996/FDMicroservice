package com.fd.FDMicroservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.UUID;

import com.fd.FDMicroservice.DurationConverter;

@Entity
@Table(name = "tbl_fraud_check")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudCheck {

    @Id
    @GeneratedValue
    private UUID id;

    @Builder.Default
    @Column(name = "fraud_limit", nullable = false)
    private BigDecimal fraudLimit = new BigDecimal("10000");

    @Builder.Default
    @Column(name = "time_interval", nullable = false)
    @Convert(converter = DurationConverter.class)
    private Duration timeInterval = Duration.ofHours(1);
}