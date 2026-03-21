package com.example.url_shortner.service;


import com.example.url_shortner.encoding.Base62Encoder;
import com.example.url_shortner.entity.UrlMapping;
import com.example.url_shortner.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    private final Base62Encoder encoder;

    private final RedisTemplate<String,String> redisTemplate;

    private final SequenceService sequenceService;

    public String shortenUrl(String longUrl){

        long id = sequenceService.getNextSequence("url_seq");
        String shortCode = encoder.encode(id);


        UrlMapping entity = new UrlMapping();
        entity.setLongUrl(longUrl);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setId(String.valueOf(id));
        entity = urlRepository.save(entity);
        entity.setShortCode(shortCode);

        urlRepository.save(entity);

        redisTemplate.opsForValue().set(shortCode,longUrl);

        return shortCode;
    }

    public String getLongUrl(String shortCode){
        String cachedUrl = redisTemplate.opsForValue().get(shortCode);
        if(cachedUrl!=null){
            return cachedUrl;
        }

        UrlMapping mapping = urlRepository.findByShortCode(shortCode)
                .orElseThrow(()->new RuntimeException("URL not found"));

        redisTemplate.opsForValue().set(shortCode, mapping.getLongUrl());

        return mapping.getLongUrl();
    }
}
