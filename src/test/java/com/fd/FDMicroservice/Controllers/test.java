package com.fd.FDMicroservice.Controllers;



import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.fd.FDMicroservice.client.TransactionClient;
import com.fd.FDMicroservice.controller.FraudController;
import com.fd.FDMicroservice.dto.FraudCheckRequest;
import com.fd.FDMicroservice.dto.FraudCheckResponse;
import com.fd.FDMicroservice.dto.TransactionSummary;
import com.fd.FDMicroservice.model.FraudCheck;
import com.fd.FDMicroservice.repository.FraudCheckRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class FraudControllerTest {

    @Mock
    private FraudCheckRepository fraudRepository;

    @Mock
    private TransactionClient transactionClient;

    @InjectMocks
    private FraudController fraudController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCheckAmountExceedsLimit() {
        FraudCheck fc = FraudCheck.builder()
                .fraudLimit(new BigDecimal("10000"))
                .timeInterval(Duration.ofHours(1))
                .build();
        when(fraudRepository.findAll()).thenReturn(List.of(fc));

        FraudCheckRequest req = new FraudCheckRequest();
        req.setCardId(UUID.randomUUID());
        req.setTransactionAmount(new BigDecimal("15000"));

        FraudCheckResponse resp = fraudController.check(req);

        assertTrue(resp.isFraudulent());
        assertTrue(resp.getReason().toLowerCase().contains("amount exceeds"));
    }

    @Test
    void testCheckTooManyRecentTransactions() {
        FraudCheck fc = FraudCheck.builder()
                .fraudLimit(new BigDecimal("10000"))
                .timeInterval(Duration.ofHours(1))
                .build();
        when(fraudRepository.findAll()).thenReturn(List.of(fc));

        FraudCheckRequest req = new FraudCheckRequest();
        req.setCardId(UUID.randomUUID());
        req.setTransactionAmount(new BigDecimal("5000"));

        List<TransactionSummary> recent = Collections.nCopies(8, new TransactionSummary());
        when(transactionClient.getTransactionsByCardBetween(any(), any(), any())).thenReturn(recent);

        FraudCheckResponse resp = fraudController.check(req);

        assertTrue(resp.isFraudulent());
        assertTrue(resp.getReason().toLowerCase().contains("more than 8 transactions"));
    }

    @Test
    void testCheckApproved() {
        FraudCheck fc = FraudCheck.builder()
                .fraudLimit(new BigDecimal("10000"))
                .timeInterval(Duration.ofHours(1))
                .build();
        when(fraudRepository.findAll()).thenReturn(List.of(fc));

        FraudCheckRequest req = new FraudCheckRequest();
        req.setCardId(UUID.randomUUID());
        req.setTransactionAmount(new BigDecimal("5000"));

        when(transactionClient.getTransactionsByCardBetween(any(), any(), any()))
                .thenReturn(Collections.emptyList());

        FraudCheckResponse resp = fraudController.check(req);

        assertFalse(resp.isFraudulent());
        assertEquals("approved", resp.getReason().toLowerCase());
    }
}

