package com.example.urlshortener.service;

import com.example.urlshortener.model.UrlMapping;
import com.example.urlshortener.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.net.URISyntaxException;
import java.security.SecureRandom;
import java.util.List;

@Service
public class UrlShortenerService {

    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int DEFAULT_CODE_LENGTH = 6;

    private final UrlMappingRepository repository;
    private final SecureRandom random = new SecureRandom();

    public UrlShortenerService(UrlMappingRepository repository) {
        this.repository = repository;
    }

    public UrlMapping createShortUrl(String originalUrl, String customCode) {
        String normalizedUrl = normalizeUrl(originalUrl);
        String shortCode = (customCode == null || customCode.isBlank())
                ? generateUniqueCode()
                : validateAndUseCustomCode(customCode.trim());

        UrlMapping mapping = new UrlMapping(shortCode, normalizedUrl);
        return repository.save(mapping);
    }

    @Transactional
    public UrlMapping getByCodeAndIncreaseCount(String code) {
        UrlMapping mapping = repository.findByShortCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Short URL not found."));
        mapping.setClickCount(mapping.getClickCount() + 1);
        return mapping;
    }

    public List<UrlMapping> getRecentLinks() {
        return repository.findTop10ByOrderByCreatedAtDesc();
    }

    private String validateAndUseCustomCode(String code) {
        if (!code.matches("^[a-zA-Z0-9_-]{3,30}$")) {
            throw new IllegalArgumentException("Custom code must be 3-30 characters and use only letters, numbers, _ or -.");
        }
        if (repository.existsByShortCode(code)) {
            throw new IllegalArgumentException("This custom short code is already in use.");
        }
        return code;
    }

    private String generateUniqueCode() {
        String code;
        do {
            code = randomCode(DEFAULT_CODE_LENGTH);
        } while (repository.existsByShortCode(code));
        return code;
    }

    private String randomCode(int length) {
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        return builder.toString();
    }

    private String normalizeUrl(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("URL cannot be empty.");
        }

        String candidate = url.trim();
        if (!candidate.startsWith("http://") && !candidate.startsWith("https://")) {
            candidate = "https://" + candidate;
        }

        try {
            URI uri = new URI(candidate);
            if (uri.getHost() == null) {
                throw new IllegalArgumentException("Enter a valid URL.");
            }
            return candidate;
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Enter a valid URL.");
        }
    }
}
