package com.inovative.taxgap.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inovative.taxgap.dto.request.TransactionUploadRequest;
import com.inovative.taxgap.dto.response.TransactionResponse;
import com.inovative.taxgap.dto.response.UploadResponse;
import com.inovative.taxgap.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    /**
     * Upload Batch Transactions
     */
    @PostMapping("/upload")
    public ResponseEntity<UploadResponse> uploadTransactions(
            @RequestBody TransactionUploadRequest request) {

        UploadResponse response =
                transactionService.uploadTransactions(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get All Transactions
     */
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions() {

        List<TransactionResponse> response =
                transactionService.getAllTransactions();

        return ResponseEntity.ok(response);
    }

    /**
     * Get Transaction By Id
     */
    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponse> getTransactionById(
            @PathVariable String transactionId) {

        TransactionResponse response =
                transactionService.getTransactionById(transactionId);

        return ResponseEntity.ok(response);
    }
}
