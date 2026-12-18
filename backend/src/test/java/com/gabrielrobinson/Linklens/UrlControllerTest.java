package com.gabrielrobinson.Linklens;

import com.gabrielrobinson.Linklens.model.ShortenedUrl;
import com.gabrielrobinson.Linklens.repository.ShortenedUrlRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.Instant;
import jakarta.persistence.EntityManager;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
class UrlControllerTest {
    private static final String DESTINATION = "https://example.org/page?q=1";
    @Autowired private ShortenedUrlRepository repository;
    private MockMvc mvc;
    @Autowired private EntityManager entityManager;

    @BeforeEach
    void setUp(WebApplicationContext context) {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void createsLinkWithGeneratedCodeAndTimestamp() throws Exception {
        mvc.perform(post("/api/urls").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"originalUrl":"https://example.org/page?q=1"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.originalUrl").value(DESTINATION))
                .andExpect(jsonPath("$.clickCount").value(0))
                .andExpect(jsonPath("$.createdAt").isNotEmpty())
                .andExpect(jsonPath("$.id").doesNotExist())
                .andExpect(result -> {
                    assertEquals(1, repository.count());
                    String code = repository.findAll().getFirst().getShortCode();
                    jsonPath("$.shortCode").value(code).match(result);
                });
    }

    @Test
    void onlyRedirectsCountAsClicks() throws Exception {
        repository.save(new ShortenedUrl(DESTINATION, "abc123", null));
        mvc.perform(get("/api/urls/abc123")).andExpect(status().isOk())
                .andExpect(jsonPath("$.clickCount").value(0));
        mvc.perform(get("/abc123")).andExpect(status().isFound())
                .andExpect(redirectedUrl(DESTINATION));
        entityManager.flush();
        entityManager.clear();
        mvc.perform(get("/api/urls/abc123")).andExpect(status().isOk())
                .andExpect(jsonPath("$.clickCount").value(1));
        entityManager.flush();
        entityManager.clear();
        assertEquals(1, repository.findByShortCode("abc123").orElseThrow().getClickCount());
    }

    @ParameterizedTest
    @ValueSource(strings = {"/missing", "/api/urls/missing"})
    void missingLinksReturn404(String path) throws Exception {
        mvc.perform(get(path)).andExpect(status().isNotFound())
                .andExpect(content().string("URL not found"));
    }

    @Test
    void expiredRedirectReturns410() throws Exception {
        repository.save(new ShortenedUrl(DESTINATION, "old", Instant.EPOCH));
        mvc.perform(get("/old")).andExpect(status().isGone())
                .andExpect(content().string("URL has expired"));
        assertEquals(0, repository.findByShortCode("old").orElseThrow().getClickCount());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "{}",
            "{\"originalUrl\":\"  \"}",
            "{\"originalUrl\":\"invalid\"}",
            "{\"originalUrl\":\"ftp://example.org\"}",
            "{\"originalUrl\":\"https://example.org\",\"expiresAt\":\"2020-01-01T00:00:00Z\"}"
    })
    void invalidRequestsDoNotCreateLinks(String body) throws Exception {
        mvc.perform(post("/api/urls").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest());
        assertEquals(0, repository.count());
    }
}
