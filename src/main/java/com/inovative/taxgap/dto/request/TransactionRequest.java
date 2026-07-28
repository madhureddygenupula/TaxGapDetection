package com.inovative.taxgap.dto.request;


import java.math.BigDecimal;
import java.time.LocalDate;

import com.inovative.taxgap.eums.TransactionType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TransactionRequest {

    @NotBlank(message = "Transaction Id is required")
    private String transactionId;

    @NotNull(message = "Transaction date is required")
    private LocalDate date;

    @NotBlank(message = "Customer Id is required")
    private String customerId;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    @Digits(integer = 15, fraction = 2)
    private BigDecimal amount;

    @NotNull(message = "Tax Rate is required")
    @DecimalMin(value = "0.00")
    private BigDecimal taxRate;

    private BigDecimal reportedTax;

    @NotNull(message = "Transaction Type is required")
    private TransactionType transactionType;

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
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

	public BigDecimal getTaxRate() {
		return taxRate;
	}

	public void setTaxRate(BigDecimal taxRate) {
		this.taxRate = taxRate;
	}

	public BigDecimal getReportedTax() {
		return reportedTax;
	}

	public void setReportedTax(BigDecimal reportedTax) {
		this.reportedTax = reportedTax;
	}

	public TransactionType getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(TransactionType transactionType) {
		this.transactionType = transactionType;
	}
    
    

}
