package ru.axefu.urlshorter.controller;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.axefu.urlshorter.dto.Link;
import ru.axefu.urlshorter.services.LinkService;

import java.net.URI;

@RestController
@RequestMapping("/r")
public class RedirectController {
    private final LinkService linkService;
    public RedirectController(LinkService linkService) {
        this.linkService = linkService;
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        Link link = linkService.resolve(code);
        linkService.incrementClick(code);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(link.getOriginalUrl()))
                .cacheControl(CacheControl.noStore())
                .build();
    }
}
