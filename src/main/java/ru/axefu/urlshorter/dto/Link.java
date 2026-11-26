package ru.axefu.urlshorter.dto;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;

public class Link {

    private final String code;
    private final String originalUrl;
    private final AtomicLong clicks;
    private final Instant createdAt;

    public Link(String code, String originalUrl) {
        this(code, originalUrl, 0, Instant.now());
    }

    public Link(
            String code,
            String originalUrl,
            long clicks,
            Instant createdAt
    ) {
        this.code = code;
        this.originalUrl = originalUrl;
        this.clicks = new AtomicLong(clicks);
        this.createdAt = createdAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public long getClicks() {
        return clicks.get();
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public String getCode() {
        return code;
    }

    public static Link fromResponse(CreateLinkResponse response) {
        return new Link(response.code(), response.originalUrl());
    }
}
