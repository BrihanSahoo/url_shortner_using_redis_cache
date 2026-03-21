package com.example.url_shortner.repository;

import com.example.url_shortner.entity.UrlMapping;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UrlRepository extends MongoRepository<UrlMapping,Long> {
    Optional<UrlMapping> findByShortCode(String shortCode);
}
