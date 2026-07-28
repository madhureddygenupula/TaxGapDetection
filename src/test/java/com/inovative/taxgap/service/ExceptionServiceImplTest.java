package com.inovative.taxgap.service;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.inovative.taxgap.entity.TaxException;
import com.inovative.taxgap.repository.TaxExceptionRepository;
import com.inovative.taxgap.service.impl.ExceptionServiceImpl;

public class ExceptionServiceImplTest {

    @Mock
    private TaxExceptionRepository repository;

    @InjectMocks
    private ExceptionServiceImpl service;

    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

    }

    @Test
    void saveException() {

        TaxException exception = new TaxException();

        service.saveException(exception);

        verify(repository).save(exception);

    }

}
