package com.example.url_shortner.limit;


import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimiter {
    private final Map<String,Integer> requestCount = new ConcurrentHashMap<>();

    public boolean allowRequest(String user){
        requestCount.putIfAbsent(user,0);

        if(requestCount.get(user)>100){
            return false;
        }

        requestCount.put(user,requestCount.get(user)+1);
        return true;
    }
}
