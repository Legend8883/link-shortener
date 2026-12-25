package org.legend8883.link_shortener.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UrlRepository extends JpaRepository<UrlEntity, Long> {
    boolean existsUrlEntityByUrlCode(String urlCode);

    Object findUrlEntityByUrlCode(String urlCode);
}
