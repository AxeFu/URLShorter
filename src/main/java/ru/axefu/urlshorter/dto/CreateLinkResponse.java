package ru.axefu.urlshorter.dto;

public record CreateLinkResponse(String code, String originalUrl, String shortUrl) {
}
