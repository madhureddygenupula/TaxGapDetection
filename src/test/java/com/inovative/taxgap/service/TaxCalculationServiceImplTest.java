package com.inovative.taxgap.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.eums.ComplianceStatus;
import com.inovative.taxgap.service.impl.TaxCalculationServiceImpl;

public class TaxCalculationServiceImplTest {

    private TaxCalculationServiceImpl service;

    @BeforeEach
    void setup() {

        service = new TaxCalculationServiceImpl();

    }

    @Test
    void calculateTax() {

        Transaction transaction = new Transaction();

        transaction.setAmount(BigDecimal.valueOf(1000));

        transaction.setTaxRate(BigDecimal.valueOf(0.18));

        transaction.setReportedTax(BigDecimal.valueOf(180));

        Transaction result = service.calculateTax(transaction);

        assertEquals(BigDecimal.valueOf(180.00),
                result.getExpectedTax());

        assertEquals(ComplianceStatus.COMPLIANT,
                result.getComplianceStatus());

    }

}
