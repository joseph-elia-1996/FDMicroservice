package com.fd.FDMicroservice.repository;


import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fd.FDMicroservice.model.FraudCheck;

public interface FraudCheckRepository extends JpaRepository<FraudCheck, UUID> {
}
