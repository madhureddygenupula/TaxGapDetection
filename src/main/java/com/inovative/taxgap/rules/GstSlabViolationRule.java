package com.inovative.taxgap.rules;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.inovative.taxgap.entity.Transaction;


@Component
public class GstSlabViolationRule implements Rule {

    @Override
    public boolean execute(Transaction transaction) {

        BigDecimal slabAmount =
                new BigDecimal("50000");

        BigDecimal requiredRate =
                new BigDecimal("0.18");

        return transaction.getAmount().compareTo(slabAmount) > 0
                && transaction.getTaxRate().compareTo(requiredRate) < 0;

    }

    @Override
    public String getRuleName() {

        return "GST_SLAB_RULE";

    }

    @Override
    public String getMessage() {

        return "GST slab violation detected.";

    }

}
