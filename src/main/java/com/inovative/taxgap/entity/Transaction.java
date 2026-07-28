package com.inovative.taxgap.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.inovative.taxgap.eums.ComplianceStatus;
import com.inovative.taxgap.eums.TransactionType;
import com.inovative.taxgap.eums.ValidationStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction extends BaseEntity {

    public Transaction(String transactionId, LocalDate date, String customerId, BigDecimal amount, BigDecimal taxRate,
			BigDecimal reportedTax, TransactionType transactionType, ValidationStatus validationStatus,
			String failureReason, BigDecimal expectedTax, BigDecimal taxGap, ComplianceStatus complianceStatus) {
		super();
		this.transactionId = transactionId;
		this.date = date;
		this.customerId = customerId;
		this.amount = amount;
		this.taxRate = taxRate;
		this.reportedTax = reportedTax;
		this.transactionType = transactionType;
		this.validationStatus = validationStatus;
		this.failureReason = failureReason;
		this.expectedTax = expectedTax;
		this.taxGap = taxGap;
		this.complianceStatus = complianceStatus;
	}

	public Transaction() {
		// TODO Auto-generated constructor stub
	}

	@Id
    @Column(name = "transaction_id", length = 50)
    private String transactionId;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String customerId;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal taxRate;

    @Column(precision = 15, scale = 2)
    private BigDecimal reportedTax;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    private ValidationStatus validationStatus;

    private String failureReason;

    @Column(precision = 15, scale = 2)
    private BigDecimal expectedTax;

    @Column(precision = 15, scale = 2)
    private BigDecimal taxGap;

    @Enumerated(EnumType.STRING)
    private ComplianceStatus complianceStatus;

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

	public ValidationStatus getValidationStatus() {
		return validationStatus;
	}

	public void setValidationStatus(ValidationStatus validationStatus) {
		this.validationStatus = validationStatus;
	}

	public String getFailureReason() {
		return failureReason;
	}

	public void setFailureReason(String failureReason) {
		this.failureReason = failureReason;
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

	public ComplianceStatus getComplianceStatus() {
		return complianceStatus;
	}

	public void setComplianceStatus(ComplianceStatus complianceStatus) {
		this.complianceStatus = complianceStatus;
	}

	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", date=" + date + ", customerId=" + customerId
				+ ", amount=" + amount + ", taxRate=" + taxRate + ", reportedTax=" + reportedTax + ", transactionType="
				+ transactionType + ", validationStatus=" + validationStatus + ", failureReason=" + failureReason
				+ ", expectedTax=" + expectedTax + ", taxGap=" + taxGap + ", complianceStatus=" + complianceStatus
				+ "]";
	}

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
	}
	
    
    
}


