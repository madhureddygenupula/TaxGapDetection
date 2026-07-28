package com.inovative.taxgap.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.inovative.taxgap.dto.response.CustomerTaxSummaryResponse;
import com.inovative.taxgap.dto.response.ExceptionSummaryResponse;


public interface ReportService {

    List<CustomerTaxSummaryResponse> getCustomerSummaryReport();

    ExceptionSummaryResponse getExceptionSummaryReport();

	@Nullable
	Object getCustomerTaxSummary();

}
