package com.inovative.taxgap.service;

import com.inovative.taxgap.entity.Transaction;

public interface RuleEngineService {

    void executeRules(Transaction transaction);

}
