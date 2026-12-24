package org.legend8883.link_shortener.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.legend8883.link_shortener.api.dto.ShortenerCreateRequest;
import org.legend8883.link_shortener.api.dto.ShortenerResponse;
import org.legend8883.link_shortener.db.UrlEntity;
import org.legend8883.link_shortener.db.UrlRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
@RequiredArgsConstructor
@Slf4j
public class ShortenerService {
    private final UrlRepository urlRepository;
    private final UrlMapper urlMapper;
    private final static String baseUrl = "http://localhost:8080/shortener/";

    public ShortenerResponse createShortUrl(ShortenerCreateRequest request) {
        log.info("Creating short url from long url: {}", request.longUrl());
        String urlCode = generateRandomUrlCode(6);

        UrlEntity urlEntity = UrlEntity.builder()
                .urlLong(request.longUrl())
                .urlCode(urlCode)
                .build();

        UrlEntity savedUrlEntity = urlRepository.save(urlEntity);

        String shortUrl = baseUrl + savedUrlEntity.getUrlCode();

        log.info("Created new short url");
        return new ShortenerResponse(
                savedUrlEntity.getUrlLong(),
                shortUrl
        );
    }

    public String redirect(String urlCode) {
        return null;
    }

    public String generateRandomUrlCode(int length) {
        String base62 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        int base62Length = base62.length();

        SecureRandom secureRandom = new SecureRandom();
        StringBuilder urlCode = new StringBuilder();

        for (int i = 0; i < length; i++) {
            char randomBase62Char = base62.charAt(secureRandom.nextInt(base62Length));
            urlCode.append(randomBase62Char);
        }

        log.info("Generated code: length={}, code={}", length, urlCode);
        return String.valueOf(urlCode);
    }
}
