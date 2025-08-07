package com.moshe.cache_mechanism.Service;

import java.util.List;

import org.springframework.lang.Nullable;

import com.moshe.cache_mechanism.Entity.Product;

public interface CacheService {

    Boolean isCached(String key);

    void saveToCache(String key, List<Product> products);

    @Nullable
    List<Product> getFromCache(String key);

    void clearExpiredCache();

}
