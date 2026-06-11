package com.pragma.monitoreo.handler;

import com.pragma.monitoreo.domain.Transaction;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class TransactionEventHandler {
    private final TransactionService transactionService;

    public TransactionEventHandler(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    public Mono<ServerResponse> handleTransactionEvent(ServerRequest request) {
        Mono<Transaction> transactionMono = request.bodyToMono(Transaction.class);
        return transactionMono
           .flatMap(transaction -> transactionService.processTransaction(transaction))
           .flatMap(transaction -> ServerResponse.ok().bodyValue(transaction))
           .onErrorResume(e -> ServerResponse.status(500).bodyValue("Error processing transaction: " + e.getMessage()));
    }
}