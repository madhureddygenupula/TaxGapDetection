package com.inovative.taxgap.rules;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.inovative.taxgap.entity.Transaction;

@Component
public class HighValueTransactionRule implements Rule {

    private static final BigDecimal THRESHOLD =
            new BigDecimal("100000");

    @Override
    public boolean execute(Transaction transaction) {

        return transaction.getAmount().compareTo(THRESHOLD) > 0;

    }

    @Override
    public String getRuleName() {

        return "HIGH_VALUE_TRANSACTION_RULE";

    }

    @Override
    public String getMessage() {

        return "Transaction amount exceeded threshold.";

    }

}
