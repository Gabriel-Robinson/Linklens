package com.gabrielrobinson.Linklens.service;

import com.gabrielrobinson.Linklens.exception.UrlExpiredException;
import com.gabrielrobinson.Linklens.exception.UrlNotFoundException;
import com.gabrielrobinson.Linklens.model.ShortenedUrl;
import com.gabrielrobinson.Linklens.repository.ShortenedUrlRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UrlServiceTest {
    private final ShortenedUrlRepository repository = mock(ShortenedUrlRepository.class);
    private final UrlService service = new UrlService(repository);
    private static final String URL = "https://example.org/docs";

    @Test
    void retriesCollisionAndSavesOnlyTheAvailableCode() {
        when(repository.existsByShortCode(anyString())).thenReturn(true, false);
        when(repository.save(any(ShortenedUrl.class))).thenAnswer(call -> call.getArgument(0));
        Instant expiry = Instant.now().plusSeconds(3600);

        ShortenedUrl link = service.shortenUrl(URL, expiry);

        var codes = ArgumentCaptor.forClass(String.class);
        verify(repository, times(2)).existsByShortCode(codes.capture());
        assertEquals(codes.getValue(), link.getShortCode());
        assertTrue(link.getShortCode().matches("[A-Za-z0-9]{6}"));
        assertEquals(URL, link.getOriginalUrl());
        assertEquals(expiry, link.getExpiresAt());
        verify(repository).save(link);
    }

    @Test
    void missingCodeCannotRecordAClick() {
        when(repository.findByShortCode("absent")).thenReturn(Optional.empty());
        assertThrows(UrlNotFoundException.class, () -> service.redirectUrl("absent"));
        verify(repository, never()).save(any());
    }

    @Test
    void expiredLinkCannotRecordAClick() {
        var link = new ShortenedUrl(URL, "old", Instant.EPOCH);
        when(repository.findByShortCode("old")).thenReturn(Optional.of(link));
        assertThrows(UrlExpiredException.class, () -> service.redirectUrl("old"));
        assertEquals(0, link.getClickCount());
        verify(repository, never()).save(any());
    }

    @Test
    void successfulRedirectSavesOneClick() {
        var link = new ShortenedUrl(URL, "live", null);
        when(repository.findByShortCode("live")).thenReturn(Optional.of(link));
        assertEquals(URL, service.redirectUrl("live"));
        assertEquals(1, link.getClickCount());
        verify(repository).save(link);
    }
}
