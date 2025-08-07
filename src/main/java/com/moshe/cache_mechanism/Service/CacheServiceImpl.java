package com.moshe.cache_mechanism.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CacheServiceImpl implements CacheService {

    private final Map<String, Object> cacheMap = new HashMap<>();
    private final Map<String, Long> expirationMap = new HashMap<>();

    /**
     * Checks if the specified key is present in the cache and has not expired.
     *
     * @param key the key to check in the cache
     * @return {@code true} if the key exists in the cache and is not expired;
     *         {@code false} otherwise
     */
    @Override
    public Boolean isCached(String key) {
        long currentTime = System.currentTimeMillis();
        long expirationTime = expirationMap.getOrDefault(key, 0L);

        // Check if the key is cached and not expired
        if (cacheMap.containsKey(key) && expirationTime > currentTime) {
            return true;
        }

        return false;
    }

    @Override
    public void saveToCache(String key, Object data, Long expirationTimeMs) {
        cacheMap.put(key, data);
        expirationMap.put(key, System.currentTimeMillis() + expirationTimeMs);
    }

    @Override
    public @Nullable Object getFromCache(String key) {
        return cacheMap.get(key);
    }

    @Override
    public void clearExpiredCache() {
        long currentTime = System.currentTimeMillis();

        for (Entry<String, Long> entry : expirationMap.entrySet()) {
            if (entry.getValue() < currentTime) {
                String key = entry.getKey();
                cacheMap.remove(key);
                expirationMap.remove(key);
                log.info("Removed expired cache for key: {}", key);
            }
        }
    }

}
