package com.inovative.taxgap.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.eums.TransactionType;
import com.inovative.taxgap.eums.ValidationStatus;
import com.inovative.taxgap.service.impl.ValidationServiceImpl;


public class ValidationServiceImplTest {

    private ValidationServiceImpl validationService;

    @BeforeEach
    void setUp() {
        validationService = new ValidationServiceImpl();
    }

    @Test
    void validateSuccess() {

        Transaction transaction = new Transaction();

        transaction.setTransactionId("TXN001");
        transaction.setCustomerId("CUS101");
        transaction.setAmount(BigDecimal.valueOf(1000));
        transaction.setDate(LocalDate.now());
        transaction.setTransactionType(TransactionType.SALE);

        Transaction result = validationService.validate(transaction);

        assertEquals(ValidationStatus.SUCCESS,
                result.getValidationStatus());
    }

    @Test
    void validateFailureAmount() {

        Transaction transaction = new Transaction();

        transaction.setAmount(BigDecimal.ZERO);

        Transaction result = validationService.validate(transaction);

        assertEquals(ValidationStatus.FAILURE,
                result.getValidationStatus());
    }

}
