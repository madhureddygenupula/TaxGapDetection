package com.inovative.taxgap.service;

import java.util.List;

import com.inovative.taxgap.dto.request.TransactionUploadRequest;
import com.inovative.taxgap.dto.response.TransactionResponse;
import com.inovative.taxgap.dto.response.UploadResponse;

public interface TransactionService {

    UploadResponse uploadTransactions(TransactionUploadRequest request);

    List<TransactionResponse> getAllTransactions();

    TransactionResponse getTransactionById(String transactionId);

}
