package org.legend8883.link_shortener.shortener.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.legend8883.link_shortener.shortener.api.dto.ShortenerCreateRequest;
import org.legend8883.link_shortener.shortener.api.dto.ShortenerResponse;
import org.legend8883.link_shortener.url.db.UrlEntity;
import org.legend8883.link_shortener.url.db.UrlRepository;
import org.legend8883.link_shortener.shortener.domain.exception.ShortenerException;
import org.legend8883.link_shortener.url.domain.exception.UrlNotFoundException;
import org.legend8883.link_shortener.shortener.domain.util.UrlCodeGenerator;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ShortenerService {
    private final UrlRepository urlRepository;
    private final UrlCodeGenerator urlCodeGenerator;

    private final static String BASE_URL = "http://localhost:8080/shortener/";
    private final static int URL_CODE_LENGTH = 6;
    private final static int MAX_ATTEMPTS_FOR_URL_CODE_GENERATION = 10;

    //====================================PUBLIC METHODS=======================================================

    public ShortenerResponse createShortUrl(ShortenerCreateRequest request) {
        log.debug("Creating short url from long url: {}", request.longUrl());
        String urlCode = getUrlCodeWithoutRepetition(URL_CODE_LENGTH);

        UrlEntity urlEntity = UrlEntity.builder()
                .urlLong(request.longUrl())
                .urlCode(urlCode)
                .build();

        UrlEntity savedUrlEntity = urlRepository.save(urlEntity);

        String shortUrl = BASE_URL + savedUrlEntity.getUrlCode();

        log.info("Created new short url");
        return new ShortenerResponse(
                savedUrlEntity.getUrlLong(),
                shortUrl
        );
    }

    public String redirect(String urlCode) {
        log.debug("Redirecting by url code: {}", urlCode);

        UrlEntity urlEntity = urlRepository.findUrlEntityByUrlCode(urlCode)
                .orElseThrow(() -> new UrlNotFoundException("Url not found"));

        return urlEntity.getUrlLong();
    }

    //====================================PRIVATE METHODS=======================================================

    private String getUrlCodeWithoutRepetition(int length) {
        for (int i = 0; i < MAX_ATTEMPTS_FOR_URL_CODE_GENERATION; i++) {
            String urlCode = urlCodeGenerator.generateRandomUrlCode(length);

            if (!urlRepository.existsUrlEntityByUrlCode(urlCode)) {
                return urlCode;
            }
        }

        throw new ShortenerException("The maximum number of attempts to generate the link code has been exceeded");
    }
}
