package com.gabrielrobinson.Linklens.model;

// Annotations come from JPA, and they define how Java objects
// map to relational databases
import jakarta.persistence.*;
import java.time.Instant;

// This class represents a database entity
@Entity
// Specifies the name of the database table
@Table(name = "shortened_urls")
public class ShortenedUrl {

    public String getOriginalUrl() {
        return originalUrl;
    }

    public Long getId() {
        return id;
    }

    public long getClickCount() {
        return clickCount;
    }

    public String getShortCode() {
        return shortCode;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    // Identifies the primary key
    @Id
    // Lets PostgreSQL generate the ID automatically
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Defines restrictions on database columns
    @Column(name = "original_url", nullable = false, columnDefinition = "TEXT")
    private String originalUrl;

    @Column(name = "short_code", nullable = false, unique = true, length = 30)
    private String shortCode;

    @Column(name = "click_count", nullable = false)
    private long clickCount = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "expires_at")
    private Instant expiresAt;

    // JPA requires a no argument constructor so it can instantiate
    // entities when retrieving records
    protected ShortenedUrl() {
    }

    public ShortenedUrl(String originalUrl, String shortCode, Instant expiresAt) {
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.expiresAt = expiresAt;
    }

    // Automatically executes before the entity is initially persisted
    // recording its creation time
    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    // Checks whether a shortened URL has expired
    public boolean isExpired() {

        if(expiresAt == null) {
            return false;
        } else if(!Instant.now().isBefore(expiresAt)) {
            return true;
        } else {
            return false;
        }
    }

    // Increments the number of times the URL has been visited
    public void incrementClickCount() {
        clickCount++;
    }


}