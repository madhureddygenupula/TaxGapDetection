package com.inovative.taxgap.service.impl;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.eums.ComplianceStatus;
import com.inovative.taxgap.service.TaxCalculationService;


@Service
public class TaxCalculationServiceImpl implements TaxCalculationService {

    @Override
    public void calculateTax(Transaction transaction) {

        if (transaction.getReportedTax() == null) {

            transaction.setComplianceStatus(
                    ComplianceStatus.NON_COMPLIANT);

            return;
        }

        BigDecimal expectedTax =
                transaction.getAmount()
                           .multiply(transaction.getTaxRate());

        transaction.setExpectedTax(expectedTax);

        BigDecimal taxGap =
                expectedTax.subtract(transaction.getReportedTax());

        transaction.setTaxGap(taxGap);

        if (taxGap.abs().compareTo(BigDecimal.ONE) <= 0) {

            transaction.setComplianceStatus(
                    ComplianceStatus.COMPLIANT);

        } else if (taxGap.compareTo(BigDecimal.ONE) > 0) {

            transaction.setComplianceStatus(
                    ComplianceStatus.UNDERPAID);

        } else {

            transaction.setComplianceStatus(
                    ComplianceStatus.OVERPAID);

        }

    }

}
