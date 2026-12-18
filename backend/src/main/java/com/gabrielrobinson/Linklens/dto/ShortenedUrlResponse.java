package com.gabrielrobinson.Linklens.dto;

import java.time.Instant;

public record ShortenedUrlResponse(

        String originalUrl,
        String shortCode,
        long clickCount,
        Instant createdAt,
        Instant expiresAt

) {

}
