package net.ramp.tech.controller;

import net.ramp.tech.dto.CreateShortUrlRequest;
import net.ramp.tech.dto.CreateShortUrlResponse;
import net.ramp.tech.service.URLShortenerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("v1/shorturl")
public class URLShortenerAPI {

    private static final Logger log = LoggerFactory.getLogger(URLShortenerAPI.class);

    private final URLShortenerService service;

    public URLShortenerAPI(URLShortenerService shortenerService) {
        this.service = shortenerService;
    }

    @PostMapping("/create")
    public ResponseEntity<CreateShortUrlResponse> shortenURL(@RequestBody CreateShortUrlRequest request) {
        if(!Objects.nonNull(request.getLongUrl())) {
            log.error("long URL cannot be empty or null");
            throw new IllegalArgumentException("Long URL is required");
        }
        return ResponseEntity.ok(service.createShortUrl(request));
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Object> redirect(@PathVariable String shortCode) {
        return service.redirectUrl(shortCode);
    }
}
