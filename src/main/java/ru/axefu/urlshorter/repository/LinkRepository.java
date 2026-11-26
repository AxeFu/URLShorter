package ru.axefu.urlshorter.repository;

import ru.axefu.urlshorter.dto.Link;

import java.util.Optional;

public interface LinkRepository {

    boolean insertIfAbsent(Link link);
    Optional<Link> findByCode(String code);
    boolean incrementClicks(String code);

}
