package org.legend8883.link_shortener.globalException;

import lombok.extern.slf4j.Slf4j;
import org.legend8883.link_shortener.shortener.domain.exception.ShortenerException;
import org.legend8883.link_shortener.url.domain.exception.UrlNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDateTime;

import static org.legend8883.link_shortener.globalException.GlobalExceptionMessages.*;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public BaseErrorResponse handleException(Exception e) {
        log.error(e.getMessage(), e);

        return new BaseErrorResponse(
                SERVER_ERROR,
                e.getMessage(),
                LocalDateTime.now()
        );
    }

    @ExceptionHandler(ShortenerException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public BaseErrorResponse handleShortenerException(ShortenerException e) {
        log.error(e.getMessage(), e);

        return new BaseErrorResponse(
                TOO_MANY_ATTEMPTS_FOR_URL_CODE,
                e.getMessage(),
                LocalDateTime.now()
        );
    }

    @ExceptionHandler(UrlNotFoundException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public BaseErrorResponse handleUrlNotFoundException(UrlNotFoundException e) {
        log.info(e.getMessage());

        return new BaseErrorResponse(
                ENTITY_NOT_FOUND,
                e.getMessage(),
                LocalDateTime.now()
        );
    }
}
