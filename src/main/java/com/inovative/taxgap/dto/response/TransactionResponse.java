package com.inovative.taxgap.dto.response;

import java.math.BigDecimal;

import com.inovative.taxgap.eums.ComplianceStatus;
import com.inovative.taxgap.eums.ValidationStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionResponse {

    private String transactionId;
    private String customerId;

    private BigDecimal amount;
    private BigDecimal reportedTax;
    private BigDecimal expectedTax;
    private BigDecimal taxGap;

    private ValidationStatus validationStatus;
    private ComplianceStatus complianceStatus;
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public BigDecimal getReportedTax() {
		return reportedTax;
	}
	public void setReportedTax(BigDecimal reportedTax) {
		this.reportedTax = reportedTax;
	}
	public BigDecimal getExpectedTax() {
		return expectedTax;
	}
	public void setExpectedTax(BigDecimal expectedTax) {
		this.expectedTax = expectedTax;
	}
	public BigDecimal getTaxGap() {
		return taxGap;
	}
	public void setTaxGap(BigDecimal taxGap) {
		this.taxGap = taxGap;
	}
	public ValidationStatus getValidationStatus() {
		return validationStatus;
	}
	public void setValidationStatus(ValidationStatus validationStatus) {
		this.validationStatus = validationStatus;
	}
	public ComplianceStatus getComplianceStatus() {
		return complianceStatus;
	}
	public void setComplianceStatus(ComplianceStatus complianceStatus) {
		this.complianceStatus = complianceStatus;
	}
    
    

}
