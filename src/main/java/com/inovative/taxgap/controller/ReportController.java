package com.inovative.taxgap.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inovative.taxgap.dto.response.CustomerTaxSummaryResponse;
import com.inovative.taxgap.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/customer-summary")
    public ResponseEntity<List<CustomerTaxSummaryResponse>>
            getCustomerSummary() {

        return ResponseEntity.ok(
                reportService.getCustomerTaxSummary());
    }

    @GetMapping("/exception-summary")
    public ResponseEntity<ExceptionSummaryResponse>
            getExceptionSummary() {

        return ResponseEntity.ok(
                reportService.getExceptionSummary());
    }
}
