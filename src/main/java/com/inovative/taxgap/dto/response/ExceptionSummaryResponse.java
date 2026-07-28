package com.inovative.taxgap.dto.response;

import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ExceptionSummaryResponse {

    private Long totalExceptions;

    private Map<String, Long> severityCount;

    private Map<String, Long> customerExceptionCount;

}
