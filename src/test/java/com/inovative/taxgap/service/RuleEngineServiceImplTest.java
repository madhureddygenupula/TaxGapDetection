package com.inovative.taxgap.service;


import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.taxgap.detection.entity.Transaction;
import com.taxgap.detection.service.impl.RuleEngineServiceImpl;

public class RuleEngineServiceImplTest {

    private RuleEngineServiceImpl service;

    @BeforeEach
    void setup() {

        service = new RuleEngineServiceImpl();

    }

    @Test
    void executeRules() {

        Transaction transaction = new Transaction();

        assertDoesNotThrow(() ->
                service.executeRules(transaction));

    }

}
