package ru.axefu.urlshorter.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.axefu.urlshorter.component.ShortCodeGenerator;
import ru.axefu.urlshorter.dto.CreateLinkResponse;
import ru.axefu.urlshorter.dto.Link;
import ru.axefu.urlshorter.exception.LinkNotFoundException;
import ru.axefu.urlshorter.repository.LinkRepository;

import java.util.Optional;

@Service
public class LinkService {

    private final int symcount;
    private final LinkRepository storage;
    private final ShortCodeGenerator generator;

    public LinkService(@Value("${symcount:7}") int symcount, ShortCodeGenerator generator, LinkRepository storage) {
        this.symcount = symcount;
        this.generator = generator;
        this.storage = storage;
    }

    public CreateLinkResponse create(String originalUrl) {
        String code = generator.generate(originalUrl, symcount);
        String shortUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .pathSegment("r", code)
                .build()
                .toUriString();
        CreateLinkResponse response = new CreateLinkResponse(
                code,
                originalUrl,
                shortUrl
        );
        storage.insertIfAbsent(Link.fromResponse(response));
        return response;
    }

    public Link resolve(String code) {
        Optional<Link> result = storage.findByCode(code);
        if (result.isEmpty()) {
            throw new LinkNotFoundException(code);
        }
        return result.get();
    }

    public void incrementClick(String code) {
        storage.incrementClicks(code);
    }
}
