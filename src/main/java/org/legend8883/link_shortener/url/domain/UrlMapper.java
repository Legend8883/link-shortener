package org.legend8883.link_shortener.url.domain;

import org.legend8883.link_shortener.shortener.api.dto.ShortenerResponse;
import org.legend8883.link_shortener.url.db.UrlEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UrlMapper {
    ShortenerResponse convertEntityToShortenerResponse(UrlEntity urlEntity);
}
