package com.inovative.taxgap.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.inovative.taxgap.repository.TaxExceptionRepository;
import com.inovative.taxgap.repository.TransactionRepository;
import com.inovative.taxgap.service.impl.ReportServiceImpl;

public class ReportServiceImplTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private TaxExceptionRepository exceptionRepository;

    @InjectMocks
    private ReportServiceImpl reportService;

    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

    }

    @Test
    void customerSummary() {

        when(transactionRepository.findAll())
                .thenReturn(new ArrayList<>());

        assertNotNull(reportService.getCustomerTaxSummary());

    }

}
