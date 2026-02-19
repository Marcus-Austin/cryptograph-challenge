package com.challenge.cryptograph.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.challenge.cryptograph.entity.TransactionEntity;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

}
