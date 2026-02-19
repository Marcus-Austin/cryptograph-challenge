package com.challenge.cryptograph.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.challenge.cryptograph.entity.TransactionEntity;
import com.challenge.cryptograph.entity.dto.CreateTransactionRequest;
import com.challenge.cryptograph.entity.dto.TransactionResponse;
import com.challenge.cryptograph.entity.dto.UpdateTransactionRequest;
import com.challenge.cryptograph.repository.TransactionRepository;

@Service
public class TransactionService {

    private TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public void create (CreateTransactionRequest request){
        var entity = new TransactionEntity();
        entity.setRawCreditCardToken(request.creditCardToken());
        entity.setRawUserDocument(request.userDocument());
        entity.setTransactionValue(request.value());

        repository.save(entity);
    }

    public TransactionResponse findById (Long id){
        var entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Transaction not found"));

        return TransactionResponse.fromEntity(entity);
    }

    public Page<TransactionResponse>findAll(int page, int pageSize){
        var content = repository.findAll(PageRequest.of(page, pageSize));
        return content.map(TransactionResponse::fromEntity);
    }

    public void update(Long id, UpdateTransactionRequest request) {

        var entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        entity.setTransactionValue(request.value());

        repository.save(entity);
    }

    public void deleteById(Long id) {
        var entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        repository.deleteById(entity.getTransactionId());
    }



}
