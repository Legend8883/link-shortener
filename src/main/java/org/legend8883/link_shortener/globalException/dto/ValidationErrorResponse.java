package org.legend8883.link_shortener.globalException.dto;

import java.util.List;

public record ValidationErrorResponse(
        List<ValidationViolation> validationViolations
) {
}
