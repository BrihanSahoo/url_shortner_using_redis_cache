package com.example.url_shortner.encoding;


import org.springframework.stereotype.Component;

@Component
public class Base62Encoder {
    private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public String encode(long num){
        StringBuilder sb = new StringBuilder();

        while (num>0){
            sb.append(BASE62.charAt((int)(num%62)));
            num/=62;
        }
        return sb.reverse().toString();
    }
}
