package com.inovative.taxgap.service;

import com.inovative.taxgap.entity.Transaction;

public interface ValidationService {

    Transaction validate(Transaction transaction);

}
