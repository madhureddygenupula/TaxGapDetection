package com.inovative.taxgap.rules;

import org.springframework.stereotype.Component;

import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.eums.TransactionType;

import org.springframework.stereotype.Component;

@Component
public class RefundValidationRule implements Rule {

    @Override
    public boolean execute(Transaction transaction) {

        return transaction.getTransactionType() ==
                TransactionType.REFUND;

    }

    @Override
    public String getRuleName() {

        return "REFUND_VALIDATION_RULE";

    }

    @Override
    public String getMessage() {

        return "Refund transaction requires validation.";

    }

}
