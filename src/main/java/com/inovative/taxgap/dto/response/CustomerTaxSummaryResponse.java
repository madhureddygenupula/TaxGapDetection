package com.inovative.taxgap.dto.response;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerTaxSummaryResponse {

    private String customerId;

    private BigDecimal totalAmount;

    private BigDecimal totalReportedTax;

    private BigDecimal totalExpectedTax;

    private BigDecimal totalTaxGap;

    private Double complianceScore;

}
