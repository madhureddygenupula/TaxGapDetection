package com.inovative.taxgap.dto.request;

import com.inovative.taxgap.eums.Severity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RuleRequest {

    @NotBlank(message = "Rule name is required")
    private String ruleName;

    private String description;

    @NotNull(message = "Enabled status is required")
    private Boolean enabled;

    @NotBlank(message = "Configuration JSON is required")
    private String configurationJson;

    @NotNull(message = "Severity is required")
    private Severity severity;

}
