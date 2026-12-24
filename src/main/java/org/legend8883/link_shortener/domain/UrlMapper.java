package org.legend8883.link_shortener.domain;

import org.legend8883.link_shortener.api.dto.ShortenerResponse;
import org.legend8883.link_shortener.db.UrlEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UrlMapper {
    ShortenerResponse convertEntityToShortenerResponse(UrlEntity urlEntity);
}
