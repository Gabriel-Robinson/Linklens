package com.gabrielrobinson.Linklens.service;

import com.gabrielrobinson.Linklens.exception.UrlExpiredException;
import com.gabrielrobinson.Linklens.exception.UrlNotFoundException;
import com.gabrielrobinson.Linklens.repository.ShortenedUrlRepository;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import com.gabrielrobinson.Linklens.model.ShortenedUrl;
import java.time.Instant;
import java.util.Optional;

// Tells spring this class contains logic that it should manage
@Service
public class UrlService {

    // Repository used to communicate with the database
    // This will be final to prevent reassigning this reference
    private final ShortenedUrlRepository repository;

    // All possible characters for a short code
    private static final String CHARACTERS =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    // Number of characters in each generated code
    private static final int CODE_LENGTH = 6;

    // Generates difficult-to-predict random numbers
    private final SecureRandom random = new SecureRandom();

    // Constructor-based dependency injection
    // Spring will automatically pass the implementation of the repository interface
    // into this services constructor
    public UrlService(ShortenedUrlRepository repository) {
        this.repository = repository;
    }

    // Generates a random six-character alphanumeric code
    private String generateShortCode() {

        StringBuilder code = new StringBuilder();

        for (int i = 0; i < CODE_LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            code.append(CHARACTERS.charAt(index));
        }

        return code.toString();
    }

    private String generateUniqueShortCode() {

        String code = generateShortCode();

        // Recursive call to this method to ensure a Unique short code
        if(repository.existsByShortCode(code)) {
            return generateUniqueShortCode();
        } else {
            return code;
        }
    }

    public ShortenedUrl shortenUrl(String originalUrl, Instant expiresAt) {
        // Generates an unused short code
        String code = generateUniqueShortCode();

        // Create a new ShortenedUrl entity
        ShortenedUrl shortenedUrl = new ShortenedUrl(originalUrl, code, expiresAt);
        // Save the entity to  PostgreeSQL and return it
        return repository.save(shortenedUrl);
    }

    public ShortenedUrl getUrlByShortCode(String shortCode) {

        return repository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("URL not found"));

    }

    public String redirectUrl(String shortCode) {
        ShortenedUrl shortenedUrl = getUrlByShortCode(shortCode);

        if(shortenedUrl.isExpired()) {
            throw new UrlExpiredException("URL has expired");
        }

        shortenedUrl.incrementClickCount();
        repository.save(shortenedUrl);
        return shortenedUrl.getOriginalUrl();
    }
}