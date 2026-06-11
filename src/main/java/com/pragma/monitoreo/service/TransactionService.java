package com.pragma.monitoreo.service;

import com.pragma.monitoreo.domain.Transaction;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class TransactionService {
    public Mono<Transaction> processTransaction(Transaction transaction) {
        // Simulate processing
        return Mono.just(transaction);
    }
}