package org.legend8883.link_shortener.globalException.dto;

public record ValidationViolation(
        String fieldName,
        String message
) {
}
