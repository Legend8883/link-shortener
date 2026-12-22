package org.legend8883.link_shortener.api.dto;

public record ShortenerResponse(
        String urlFull,
        String urlShort
) {
}
