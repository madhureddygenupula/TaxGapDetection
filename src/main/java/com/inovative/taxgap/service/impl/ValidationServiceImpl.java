package com.inovative.taxgap.service.impl;

import org.springframework.stereotype.Service;

import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.eums.ValidationStatus;
import com.inovative.taxgap.service.ValidationService;


@Service
public class ValidationServiceImpl implements ValidationService {

    @Override
    public Transaction validate(Transaction transaction) {

        if (transaction.getAmount() == null ||
                transaction.getAmount().doubleValue() <= 0) {

            transaction.setValidationStatus(ValidationStatus.FAILURE);
            transaction.setFailureReason("Amount must be greater than zero");

            return transaction;
        }

        if (transaction.getCustomerId() == null ||
                transaction.getCustomerId().isBlank()) {

            transaction.setValidationStatus(ValidationStatus.FAILURE);
            transaction.setFailureReason("Customer Id is mandatory");

            return transaction;
        }

        if (transaction.getDate() == null) {

            transaction.setValidationStatus(ValidationStatus.FAILURE);
            transaction.setFailureReason("Transaction date is mandatory");

            return transaction;
        }

        if (transaction.getTransactionType() == null) {

            transaction.setValidationStatus(ValidationStatus.FAILURE);
            transaction.setFailureReason("Transaction Type is mandatory");

            return transaction;
        }

        transaction.setValidationStatus(ValidationStatus.SUCCESS);

        return transaction;
    }

}
