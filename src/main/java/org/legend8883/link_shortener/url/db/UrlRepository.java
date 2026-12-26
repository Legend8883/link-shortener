package org.legend8883.link_shortener.url.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<UrlEntity, Long> {
    boolean existsUrlEntityByUrlCode(String urlCode);

    Optional<UrlEntity> findUrlEntityByUrlCode(String urlCode);
}
