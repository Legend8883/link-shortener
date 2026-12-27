package org.legend8883.link_shortener.globalException;

import lombok.experimental.UtilityClass;

@UtilityClass
public final class GlobalExceptionMessages {
    public final static String SERVER_ERROR = "Server error, try again";
    public final static String ENTITY_NOT_FOUND = "Entity not found";
    public final static String TOO_MANY_ATTEMPTS_FOR_URL_CODE = "Used too many attempts for getting url code";
    public final static String CREATE_SHORT_LINK_ERROR = "Could not create short link, try again";
}
