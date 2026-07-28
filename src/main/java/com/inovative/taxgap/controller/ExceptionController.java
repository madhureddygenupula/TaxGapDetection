package com.inovative.taxgap.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inovative.taxgap.dto.response.ExceptionResponse;
import com.inovative.taxgap.eums.Severity;
import com.inovative.taxgap.service.ExceptionService;

@RestController
@RequestMapping("/api/exceptions")
public class ExceptionController {

    private final ExceptionService exceptionService;

    public ExceptionController(ExceptionService exceptionService) {
        this.exceptionService = exceptionService;
    }

    /**
     * Get all exceptions
     */
    @GetMapping
    public ResponseEntity<List<ExceptionResponse>> getAllExceptions() {

        return ResponseEntity.ok(exceptionService.getAllExceptions());
    }

    /**
     * Get exceptions by customerId
     */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<ExceptionResponse>> getExceptionsByCustomerId(
            @PathVariable String customerId) {

        return ResponseEntity.ok(
                exceptionService.getExceptionsByCustomerId(customerId));
    }

    /**
     * Get exceptions by severity
     */
    @GetMapping("/severity/{severity}")
    public ResponseEntity<List<ExceptionResponse>> getExceptionsBySeverity(
            @PathVariable Severity severity) {

        return ResponseEntity.ok(
                exceptionService.getExceptionsBySeverity(severity));
    }

    /**
     * Get exceptions by rule name
     */
    @GetMapping("/rule/{ruleName}")
    public ResponseEntity<List<ExceptionResponse>> getExceptionsByRuleName(
            @PathVariable String ruleName) {

        return ResponseEntity.ok(
                exceptionService.getExceptionsByRuleName(ruleName));
    }
}
