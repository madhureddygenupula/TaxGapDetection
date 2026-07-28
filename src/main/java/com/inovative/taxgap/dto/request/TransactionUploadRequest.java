package com.inovative.taxgap.dto.request;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class TransactionUploadRequest {

    @Valid
    @NotEmpty(message = "Transaction list cannot be empty")
    private List<TransactionRequest> transactions;

}
