package org.legend8883.link_shortener.globalException;

import lombok.extern.slf4j.Slf4j;
import org.legend8883.link_shortener.globalException.dto.BaseErrorResponse;
import org.legend8883.link_shortener.globalException.dto.ValidationErrorResponse;
import org.legend8883.link_shortener.globalException.dto.ValidationViolation;
import org.legend8883.link_shortener.shortener.domain.exception.ShortenerException;
import org.legend8883.link_shortener.url.domain.exception.UrlNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

import static org.legend8883.link_shortener.globalException.GlobalExceptionMessages.*;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public BaseErrorResponse handleException(Exception e) {
        log.error(e.getMessage(), e);

        return new BaseErrorResponse(
                SERVER_ERROR,
                SERVER_ERROR,
                LocalDateTime.now()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ValidationErrorResponse handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e
    ) {
        log.info(e.getMessage());

        List<ValidationViolation> validationViolations = e.getBindingResult().getFieldErrors().stream()
                .map(
                        violation -> new ValidationViolation(
                                violation.getField(),
                                violation.getDefaultMessage()
                        )
                ).toList();

        return new ValidationErrorResponse(validationViolations);
    }


    @ExceptionHandler(ShortenerException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public BaseErrorResponse handleShortenerException(ShortenerException e) {
        log.error(e.getMessage(), e);

        return new BaseErrorResponse(
                CREATE_SHORT_LINK_ERROR,
                e.getMessage(),
                LocalDateTime.now()
        );
    }

    @ExceptionHandler(UrlNotFoundException.class)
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
