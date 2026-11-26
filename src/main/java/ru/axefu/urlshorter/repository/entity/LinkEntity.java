package ru.axefu.urlshorter.repository.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "links")
public class LinkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(name = "original_url", nullable = false, columnDefinition = "TEXT")
    private String originalUrl;

    @Column(nullable = false)
    private long clicks;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected LinkEntity() {}

    public LinkEntity(String code, String originalUrl) {
        this.code = code;
        this.originalUrl = originalUrl;
        this.clicks = 0;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public long getClicks() {
        return clicks;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
