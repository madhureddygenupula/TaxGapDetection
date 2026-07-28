package com.inovative.taxgap.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.inovative.taxgap.dto.response.CustomerTaxSummaryResponse;
import com.inovative.taxgap.dto.response.ExceptionSummaryResponse;
import com.inovative.taxgap.entity.TaxException;
import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.eums.ValidationStatus;
import com.inovative.taxgap.repository.TaxExceptionRepository;
import com.inovative.taxgap.repository.TransactionRepository;
import com.inovative.taxgap.service.ReportService;

@Service
public class ReportServiceImpl implements ReportService {

    private final TransactionRepository transactionRepository;
    private final TaxExceptionRepository taxExceptionRepository;

    public ReportServiceImpl(TransactionRepository transactionRepository,
                             TaxExceptionRepository taxExceptionRepository) {

        this.transactionRepository = transactionRepository;
        this.taxExceptionRepository = taxExceptionRepository;
    }

    @Override
    public List<CustomerTaxSummaryResponse> getCustomerTaxSummary() {

        List<Transaction> transactions = transactionRepository.findAll();

        Map<String, CustomerTaxSummaryResponse> reportMap = new HashMap<>();

        for (Transaction transaction : transactions) {

            String customerId = transaction.getCustomerId();

            CustomerTaxSummaryResponse report =
                    reportMap.getOrDefault(customerId,
                            new CustomerTaxSummaryResponse());

            report.setCustomerId(customerId);

            report.setTotalAmount(
                    safe(report.getTotalAmount())
                            .add(safe(transaction.getAmount())));

            report.setTotalReportedTax(
                    safe(report.getTotalReportedTax())
                            .add(safe(transaction.getReportedTax())));

            report.setTotalExpectedTax(
                    safe(report.getTotalExpectedTax())
                            .add(safe(transaction.getExpectedTax())));

            report.setTotalTaxGap(
                    safe(report.getTotalTaxGap())
                            .add(safe(transaction.getTaxGap())));

            reportMap.put(customerId, report);
        }

        for (CustomerTaxSummaryResponse report : reportMap.values()) {

            List<Transaction> customerTransactions =
                    transactions.stream()
                            .filter(t -> t.getCustomerId()
                                    .equals(report.getCustomerId()))
                            .toList();

            long totalTransactions = customerTransactions.size();

            long failedTransactions = customerTransactions.stream()
                    .filter(t -> t.getValidationStatus()
                            == ValidationStatus.FAILURE)
                    .count();

            double score = 100;

            if (totalTransactions > 0) {

                score = 100 - ((double) failedTransactions
                        / totalTransactions) * 100;
            }

            report.setComplianceScore(
                    BigDecimal.valueOf(score)
                            .setScale(2, RoundingMode.HALF_UP)
                            .doubleValue());
        }

        return new ArrayList<>(reportMap.values());
    }

    @Override
    public ExceptionSummaryResponse getExceptionSummary() {

        List<TaxException> exceptions =
                taxExceptionRepository.findAll();

        ExceptionSummaryResponse response =
                new ExceptionSummaryResponse();

        response.setTotalExceptions((long) exceptions.size());

        Map<String, Long> severityCount = new HashMap<>();

        Map<String, Long> customerCount = new HashMap<>();

        for (TaxException exception : exceptions) {

            severityCount.put(
                    exception.getSeverity().name(),
                    severityCount.getOrDefault(
                            exception.getSeverity().name(), 0L) + 1);

            customerCount.put(
                    exception.getCustomerId(),
                    customerCount.getOrDefault(
                            exception.getCustomerId(), 0L) + 1);
        }

        response.setSeverityCount(severityCount);

        response.setCustomerExceptionCount(customerCount);

        return response;
    }

    private BigDecimal safe(BigDecimal value) {

        return value == null ? BigDecimal.ZERO : value;
    }
}
