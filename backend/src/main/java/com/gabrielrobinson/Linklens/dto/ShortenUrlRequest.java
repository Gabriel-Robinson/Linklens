package com.gabrielrobinson.Linklens.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;
import java.time.Instant;
import jakarta.validation.constraints.Pattern;
public record ShortenUrlRequest(

        @NotBlank(message = "URL cannot be empty")
        @URL(message = "Invalid URL format")
        @Pattern(
                regexp = "(?i)^https?://.+$",
                message = "URL must start with http:// or https://"
        )
        String originalUrl,

        @Future(message = "Expiration date must be in the future")
        Instant expiresAt

) {}

