package ru.axefu.urlshorter.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import ru.axefu.urlshorter.dto.Link;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("local")
public class MemoryRepository implements LinkRepository{

    private final Map<String, Link> storage = new ConcurrentHashMap<>();

    @Override
    public boolean insertIfAbsent(Link link) {
        return storage.putIfAbsent(link.getCode(), link) != null;
    }

    @Override
    public Optional<Link> findByCode(String code) {
        return Optional.of(storage.get(code));
    }

    @Override
    public boolean incrementClicks(String code) {
        Optional<Link> result = findByCode(code);
        if (result.isEmpty()) return false;
        Link link = result.get();
        storage.put(link.getCode(), new Link(link.getCode(), link.getOriginalUrl(), link.getClicks()+1, link.getCreatedAt()));
        return true;
    }
}
