package com.inovative.taxgap.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inovative.taxgap.dto.response.ExceptionResponse;
import com.inovative.taxgap.entity.TaxException;
import com.inovative.taxgap.eums.Severity;
import com.inovative.taxgap.repository.TaxExceptionRepository;
import com.inovative.taxgap.service.ExceptionService;

@Service
public class ExceptionServiceImpl implements ExceptionService {

    @Autowired
    private TaxExceptionRepository taxExceptionRepository;

    @Override
    public List<ExceptionResponse> getAllExceptions() {

        List<TaxException> exceptions = taxExceptionRepository.findAll();

        List<ExceptionResponse> responseList = new ArrayList<>();

        for (TaxException exception : exceptions) {
            responseList.add(convertToResponse(exception));
        }

        return responseList;
    }

    @Override
    public List<ExceptionResponse> getExceptionsByCustomerId(String customerId) {

        List<TaxException> exceptions =
                taxExceptionRepository.findByCustomerId(customerId);

        List<ExceptionResponse> responseList = new ArrayList<>();

        for (TaxException exception : exceptions) {
            responseList.add(convertToResponse(exception));
        }

        return responseList;
    }

    @Override
    public List<ExceptionResponse> getExceptionsBySeverity(Severity severity) {

        List<TaxException> exceptions =
                taxExceptionRepository.findBySeverity(severity);

        List<ExceptionResponse> responseList = new ArrayList<>();

        for (TaxException exception : exceptions) {
            responseList.add(convertToResponse(exception));
        }

        return responseList;
    }

    @Override
    public List<ExceptionResponse> getExceptionsByRuleName(String ruleName) {

        List<TaxException> exceptions =
                taxExceptionRepository.findByRuleName(ruleName);

        List<ExceptionResponse> responseList = new ArrayList<>();

        for (TaxException exception : exceptions) {
            responseList.add(convertToResponse(exception));
        }

        return responseList;
    }

    private ExceptionResponse convertToResponse(TaxException exception) {

        ExceptionResponse response = new ExceptionResponse();

        response.setId(exception.getId());
        response.setTransactionId(exception.getTransactionId());
        response.setCustomerId(exception.getCustomerId());
        response.setRuleName(exception.getRuleName());
        response.setSeverity(exception.getSeverity());
        response.setMessage(exception.getMessage());
        response.setTimestamp(exception.getTimestamp());

        return response;
    }
}
