package org.legend8883.link_shortener.shortener.domain.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Slf4j
@Component
public class UrlCodeGenerator {
    private final static String BASE62 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private final SecureRandom secureRandom = new SecureRandom();

    public String generateRandomUrlCode(int length) {
        StringBuilder urlCode = new StringBuilder(length);
        int base62Length = BASE62.length();

        for (int i = 0; i < length; i++) {
            char randomBase62Char = BASE62.charAt(secureRandom.nextInt(base62Length));
            urlCode.append(randomBase62Char);
        }

        log.debug("Generated code: length={}, code={}", length, urlCode);
        return urlCode.toString();
    }

}
