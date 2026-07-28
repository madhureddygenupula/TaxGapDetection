package com.inovative.taxgap.service;

import java.util.List;

import com.inovative.taxgap.dto.response.ExceptionResponse;
import com.inovative.taxgap.entity.TaxException;
import com.inovative.taxgap.eums.Severity;

public interface ExceptionService {

    void saveException(TaxException taxException);

    List<ExceptionResponse> getAllExceptions();

    List<ExceptionResponse> getExceptionsByCustomerId(String customerId);

    List<ExceptionResponse> getExceptionsBySeverity(Severity severity);

    List<ExceptionResponse> getExceptionsByRuleName(String ruleName);
}