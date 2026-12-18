package com.gabrielrobinson.Linklens.controller;

import com.gabrielrobinson.Linklens.service.UrlService;
import org.springframework.web.bind.annotation.RestController;
import com.gabrielrobinson.Linklens.dto.ShortenUrlRequest;
import com.gabrielrobinson.Linklens.dto.ShortenedUrlResponse;
import com.gabrielrobinson.Linklens.model.ShortenedUrl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.net.URI;

// This class will handle HTTP request and returns response data
@RestController
public class UrlController {

    private final UrlService urlService;

    // Constructor-based dependency injection
    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    // Creates a new shortened URL
    // POST tells spring to execute this method with a request

    @PostMapping("/api/urls")
    public ResponseEntity<ShortenedUrlResponse> shortenUrl(
            // RequestBody will convert incoming JSON into java record
            // Valid tells spring to enforce validation rules before execution
            @Valid @RequestBody ShortenUrlRequest request) {

        // Pass the request data to the service
        ShortenedUrl url = urlService.shortenUrl(
                request.originalUrl(),
                request.expiresAt()
        );

        // Return HTTP 201 Created with the response data
        return ResponseEntity.status(HttpStatus.CREATED).body(mapToResponse(url));
    }

    // Redirects the user to the original URL
    @GetMapping("/{shortCode}")
    // PathVariable extracts a value directly from the URL and assigns to parameter
    // Void indicates that the HTTP won't contain a response body. The browser receives
    // redirect instructions through HTTP headers
    public ResponseEntity<Void> redirectUrl(@PathVariable String shortCode) {

        // Retrieve the original URL and increment the click count
        String originalUrl = urlService.redirectUrl(shortCode);

        // Return a temporary redirect to the original URL
        return ResponseEntity.status(HttpStatus.FOUND)
                // URI.create converts the string into a Java URI object
                // .location sets the HTTP location header
                .location(URI.create(originalUrl))
                // Finishes constructing HTTP response without adding a body
                .build();
    }

    @GetMapping("/api/urls/{shortCode}")
    public ResponseEntity<ShortenedUrlResponse> getUrlStats(
            @PathVariable String shortCode) {

        ShortenedUrl url = urlService.getUrlByShortCode(shortCode);

        return ResponseEntity.ok(mapToResponse(url));
    }

    // Converts a ShortenedUrl entity into a response DTO
    private ShortenedUrlResponse mapToResponse(ShortenedUrl url) {
        return new ShortenedUrlResponse(
                url.getOriginalUrl(),
                url.getShortCode(),
                url.getClickCount(),
                url.getCreatedAt(),
                url.getExpiresAt()
        );
    }
}