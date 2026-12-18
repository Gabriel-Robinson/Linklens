package com.gabrielrobinson.Linklens.model;

import org.junit.jupiter.api.Test;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;

class ShortenedUrlTest {
    @Test
    void onlyPastDeadlinesAreExpiredAmongTheseCases() {
        assertFalse(link(null).isExpired());
        assertFalse(link(Instant.MAX).isExpired());
        assertTrue(link(Instant.EPOCH).isExpired());
    }

    @Test
    void counterStartsAtZeroAndAccumulatesClicks() {
        ShortenedUrl url = link(null);
        assertEquals(0, url.getClickCount());
        url.incrementClickCount();
        url.incrementClickCount();
        assertEquals(2, url.getClickCount());
    }

    private ShortenedUrl link(Instant expiry) {
        return new ShortenedUrl("https://example.org", "abc123", expiry);
    }
}
