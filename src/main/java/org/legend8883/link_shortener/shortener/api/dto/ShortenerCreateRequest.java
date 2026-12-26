package org.legend8883.link_shortener.shortener.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record ShortenerCreateRequest(
        @URL
        @NotBlank
        @Size(max = 8000)
        String longUrl
) {
}
