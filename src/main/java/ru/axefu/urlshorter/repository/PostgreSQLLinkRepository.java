package ru.axefu.urlshorter.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import ru.axefu.urlshorter.dto.Link;
import ru.axefu.urlshorter.repository.entity.LinkEntity;
import ru.axefu.urlshorter.repository.jpa.JpaLinkRepository;

import java.util.Optional;

@Repository
@Profile("postgres")
public class PostgreSQLLinkRepository implements LinkRepository {

    private final JpaLinkRepository jpa;

    public PostgreSQLLinkRepository(JpaLinkRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public boolean insertIfAbsent(Link link) {
        int insertedRows = jpa.insertIfAbsent(
                link.getCode(),
                link.getOriginalUrl(),
                link.getClicks(),
                link.getCreatedAt()
        );
        return insertedRows > 0;
    }

    @Override
    public Optional<Link> findByCode(String code) {
        return jpa.findByCode(code).map(this::toDomain);
    }

    @Override
    public boolean incrementClicks(String code) {
        return jpa.incrementClicks(code) > 0;
    }

    private Link toDomain(LinkEntity entity) {
        return new Link(
                entity.getCode(),
                entity.getOriginalUrl(),
                entity.getClicks(),
                entity.getCreatedAt()
        );
    }
}
