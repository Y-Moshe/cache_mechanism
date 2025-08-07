package com.moshe.cache_mechanism.Service;

import org.springframework.lang.Nullable;

public interface CacheService {

    Boolean isCached(String key);

    void saveToCache(String key, Object data, Long expirationTimeMs);

    @Nullable
    Object getFromCache(String key);

    void clearExpiredCache();

}
