package com.inovative.taxgap.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UploadResponse {

    private int totalTransactions;
    private int successfulTransactions;
    private int failedTransactions;

}
