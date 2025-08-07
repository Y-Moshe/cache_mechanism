package com.moshe.cache_mechanism.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import com.moshe.cache_mechanism.Entity.Product;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CacheServiceImpl implements CacheService {

    private final Map<String, List<Product>> cacheMap = new HashMap<>();
    private final Map<String, Long> expirationMap = new HashMap<>();

    @Override
    public Boolean isCached(String key) {
        return cacheMap.containsKey(key);
    }

    @Override
    public void saveToCache(String key, List<Product> products) {
        cacheMap.put(key, products);
        expirationMap.put(key, System.currentTimeMillis() + 60000); // 1 minute expiration
    }

    @Override
    public @Nullable List<Product> getFromCache(String key) {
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
