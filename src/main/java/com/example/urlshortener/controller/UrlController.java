package com.example.urlshortener.controller;

import com.example.urlshortener.model.UrlMapping;
import com.example.urlshortener.service.UrlShortenerService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class UrlController {

    private final UrlShortenerService service;

    public UrlController(UrlShortenerService service) {
        this.service = service;
    }

    @PostMapping("/api/shorten")
    @ResponseBody
    public ResponseEntity<?> shorten(@RequestBody ShortenRequest request, HttpServletRequest httpRequest) {
        try {
            UrlMapping mapping = service.createShortUrl(request.getUrl(), request.getCustomCode());
            String baseUrl = httpRequest.getScheme() + "://" + httpRequest.getServerName() + ":" + httpRequest.getServerPort();

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("originalUrl", mapping.getOriginalUrl());
            response.put("shortCode", mapping.getShortCode());
            response.put("shortUrl", baseUrl + "/r/" + mapping.getShortCode());
            response.put("clickCount", mapping.getClickCount());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/api/links")
    @ResponseBody
    public List<Map<String, Object>> recentLinks(HttpServletRequest httpRequest) {
        String baseUrl = httpRequest.getScheme() + "://" + httpRequest.getServerName() + ":" + httpRequest.getServerPort();
        return service.getRecentLinks().stream().map(mapping -> {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("originalUrl", mapping.getOriginalUrl());
            item.put("shortCode", mapping.getShortCode());
            item.put("shortUrl", baseUrl + "/r/" + mapping.getShortCode());
            item.put("clickCount", mapping.getClickCount());
            item.put("createdAt", mapping.getCreatedAt().toString());
            return item;
        }).toList();
    }

    @GetMapping("/r/{code}")
    public String redirect(@PathVariable @NotBlank String code) {
        try {
            UrlMapping mapping = service.getByCodeAndIncreaseCount(code);
            return "redirect:" + mapping.getOriginalUrl();
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    public static class ShortenRequest {
        private String url;
        private String customCode;

        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
        public String getCustomCode() { return customCode; }
        public void setCustomCode(String customCode) { this.customCode = customCode; }
    }
}
