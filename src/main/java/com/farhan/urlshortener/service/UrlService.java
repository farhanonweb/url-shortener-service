package com.farhan.urlshortener.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.farhan.urlshortener.entity.UrlMapping;
import com.farhan.urlshortener.repository.UrlRepository;
import com.farhan.urlshortener.util.Base62Encoder;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlRepository repository;

    public String shortenUrl(String originalUrl) {

        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(originalUrl);

        UrlMapping saved = repository.save(mapping);

        String shortCode = Base62Encoder.encode(saved.getId());
        saved.setShortCode(shortCode);

        repository.save(saved);

        return "http://localhost:8080/" + shortCode;
    }

    public String getOriginalUrl(String shortCode) {

        UrlMapping mapping = repository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        mapping.setClickCount(mapping.getClickCount() + 1);
        repository.save(mapping);

        return mapping.getOriginalUrl();
    }
}