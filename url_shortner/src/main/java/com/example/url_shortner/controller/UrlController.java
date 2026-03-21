package com.example.url_shortner.controller;


import com.example.url_shortner.dto.UrlRequest;
import com.example.url_shortner.limit.RateLimiter;
import com.example.url_shortner.service.UrlService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/url")
@RequiredArgsConstructor
public class UrlController {

    private final UrlService service;
    private final RateLimiter rateLimiter;


    @PostMapping("/shorten")
    public ResponseEntity<?> shortenUrl(@RequestBody UrlRequest request,
                                        HttpServletRequest httpRequest){

        String user = httpRequest.getRemoteAddr();

        if(!rateLimiter.allowRequest(user)){
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Rate Limit Exceeded");
        }

        String shortCode = service.shortenUrl(request.getUrl());
        return ResponseEntity.ok(shortCode);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirect(@PathVariable String shortCode){
        String longUrl = service.getLongUrl(shortCode);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }
}
