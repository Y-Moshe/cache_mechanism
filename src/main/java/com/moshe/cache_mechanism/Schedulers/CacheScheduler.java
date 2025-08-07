package com.moshe.cache_mechanism.Schedulers;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.moshe.cache_mechanism.Service.CacheService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class CacheScheduler {

    private final CacheService cacheService;

    @Scheduled(fixedRate = 60000) // Runs every 60 seconds
    public void scheduleCacheCleanup() {
        cacheService.clearExpiredCache();
    }

}
