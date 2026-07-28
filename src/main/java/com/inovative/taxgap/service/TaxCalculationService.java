package com.inovative.taxgap.service;

import com.inovative.taxgap.entity.Transaction;

public interface TaxCalculationService {

    void calculateTax(Transaction transaction);

}
