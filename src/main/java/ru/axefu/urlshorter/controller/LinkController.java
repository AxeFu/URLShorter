package ru.axefu.urlshorter.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.axefu.urlshorter.dto.CreateLinkRequest;
import ru.axefu.urlshorter.dto.CreateLinkResponse;
import ru.axefu.urlshorter.services.LinkService;

import java.net.URI;

@RestController
public class LinkController {

    private final LinkService linkService;
    public LinkController(LinkService linkService) {
        this.linkService = linkService;
    }

    @PostMapping("/api/links")
    public ResponseEntity<CreateLinkResponse> links(@RequestBody CreateLinkRequest request) {
        URI.create(request.originalUrl());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(linkService.create(request.originalUrl()));
    }
}
