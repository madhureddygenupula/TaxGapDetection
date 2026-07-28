package com.inovative.taxgap.mapper;

import org.springframework.stereotype.Component;

import com.inovative.taxgap.dto.request.TransactionRequest;
import com.inovative.taxgap.dto.response.TransactionResponse;
import com.inovative.taxgap.entity.Transaction;

@Component
public class TransactionMapper {

    public Transaction toEntity(TransactionRequest request) {

        Transaction transaction = new Transaction();

        transaction.setTransactionId(request.getTransactionId());
        transaction.setDate(request.getDate());
        transaction.setCustomerId(request.getCustomerId());
        transaction.setAmount(request.getAmount());
        transaction.setTaxRate(request.getTaxRate());
        transaction.setReportedTax(request.getReportedTax());
        transaction.setTransactionType(request.getTransactionType());

        return transaction;
    }
    public TransactionResponse toResponse(Transaction transaction) {

        TransactionResponse response = new TransactionResponse();

        response.setTransactionId(transaction.getTransactionId());
        response.setCustomerId(transaction.getCustomerId());
        response.setAmount(transaction.getAmount());
        response.setReportedTax(transaction.getReportedTax());
        response.setExpectedTax(transaction.getExpectedTax());
        response.setTaxGap(transaction.getTaxGap());
        response.setValidationStatus(transaction.getValidationStatus());
        response.setComplianceStatus(transaction.getComplianceStatus());

        return response;
    }
}
