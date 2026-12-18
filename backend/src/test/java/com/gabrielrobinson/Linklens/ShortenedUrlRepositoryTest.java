package com.gabrielrobinson.Linklens;

import com.gabrielrobinson.Linklens.model.ShortenedUrl;
import com.gabrielrobinson.Linklens.repository.ShortenedUrlRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ShortenedUrlRepositoryTest {
    @Autowired private ShortenedUrlRepository repository;

    @Test
    void findsSavedCodesCaseSensitively() {
        var saved = repository.saveAndFlush(new ShortenedUrl("https://example.org", "MiXeD", null));
        assertNotNull(saved.getCreatedAt());
        assertTrue(repository.existsByShortCode("MiXeD"));
        assertFalse(repository.existsByShortCode("mixed"));
        assertEquals(saved.getId(), repository.findByShortCode("MiXeD").orElseThrow().getId());
        assertTrue(repository.findByShortCode("mixed").isEmpty());
    }

    @Test
    void databaseRejectsDuplicateCodes() {
        repository.saveAndFlush(new ShortenedUrl("https://example.org", "dup", null));
        var duplicate = new ShortenedUrl("https://example.com", "dup", null);
        assertThrows(DataIntegrityViolationException.class, () -> repository.saveAndFlush(duplicate));
    }
}
