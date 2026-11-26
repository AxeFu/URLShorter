package ru.axefu.urlshorter.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import ru.axefu.urlshorter.repository.entity.LinkEntity;

import java.time.Instant;
import java.util.Optional;

public interface JpaLinkRepository extends JpaRepository<LinkEntity, Long> {

    Optional<LinkEntity> findByCode(String code);

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO links (
            code,
            original_url,
            clicks,
            created_at
        )
        VALUES (
            :code,
            :originalUrl,
            :clicks,
            :createAt
        )
        ON CONFLICT (code) DO NOTHING
        """, nativeQuery = true)
    int insertIfAbsent(
            @Param("code") String code,
            @Param("originalUrl") String originalUrl,
            @Param("clicks") long clicks,
            @Param("createAt") Instant createAt);

    @Modifying
    @Transactional
    @Query("""
        UPDATE LinkEntity l
        SET l.clicks = l.clicks + 1
        WHERE l.code = :code
        """)
    int incrementClicks(@Param("code") String code);
}
