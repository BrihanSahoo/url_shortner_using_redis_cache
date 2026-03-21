package com.example.url_shortner.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "url_mapping")
public class UrlMapping {
    @Id
    private String id;

    @Indexed(unique = true)
    private String shortCode;

    private String longUrl;

    private LocalDateTime createdAt;
}
