package org.legend8883.link_shortener.shortener.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.legend8883.link_shortener.shortener.api.dto.ShortenerCreateRequest;
import org.legend8883.link_shortener.shortener.api.dto.ShortenerResponse;
import org.legend8883.link_shortener.shortener.domain.ShortenerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Tag(name = "Сокращение ссылок")
@RestController
@RequestMapping("/shortener")
@RequiredArgsConstructor
public class ShortenerController {
    private final ShortenerService shortenerService;

    @Operation(summary = "Создать короткую ссылку")
    @PostMapping
    public ResponseEntity<ShortenerResponse> createShortUrl(
            @RequestBody @Valid ShortenerCreateRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(shortenerService.createShortUrl(request));
    }

    @Operation(summary = "Переход по короткой ссылке")
    @GetMapping("/{url_code}")
    public ResponseEntity<Void> redirect(
            @Parameter(description = "Код короткой ссылки")
            @PathVariable("url_code") String urlCode
    ) {
        String fullUrl = shortenerService.redirect(urlCode);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(fullUrl))
                .build();
    }

}
