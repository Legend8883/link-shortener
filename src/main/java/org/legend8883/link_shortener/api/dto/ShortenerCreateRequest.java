package org.legend8883.link_shortener.api.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record ShortenerCreateRequest(
        @URL
        @NotBlank
        String longUrl
) {
}
