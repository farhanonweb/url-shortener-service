package com.farhan.urlshortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.farhan.urlshortener.entity.UrlMapping;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlMapping, Long> {
    Optional<UrlMapping> findByShortCode(String shortCode);
}