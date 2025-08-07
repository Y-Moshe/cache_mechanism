package com.moshe.cache_mechanism.Aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.moshe.cache_mechanism.Annotation.UseCache;
import com.moshe.cache_mechanism.DTO.SearchResult;
import com.moshe.cache_mechanism.Service.CacheService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Aspect to handle the @UseCache annotation.
 * Automatically caches method results and returns cached values when available.
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class UseCacheAspect {

    private final CacheService cacheService;

    @Around("@annotation(useCache)")
    public Object handleCaching(ProceedingJoinPoint joinPoint, UseCache useCache) throws Throwable {
        long startTime = System.currentTimeMillis();
        String cacheKey = getCacheKey(joinPoint);

        // Check if result is already cached
        if (cacheService.isCached(cacheKey)) {
            Object data = cacheService.getFromCache(cacheKey);
            if (data != null) {
                log.debug("Cache hit for key: {}", cacheKey);

                if (data instanceof ResponseEntity) {
                    @SuppressWarnings("unchecked")
                    ResponseEntity<SearchResult> responseEntity = (ResponseEntity<SearchResult>) data;
                    SearchResult result = responseEntity.getBody();
                    if (result != null) {
                        result.setSource("Cache");
                        result.setTimeTookInMS(System.currentTimeMillis() - startTime);
                    }
                }

                return data;
            }
        }

        // Execute the method if not cached
        Object result = joinPoint.proceed();

        // Cache the result with the specified expiration time
        if (result != null)
            cacheService.saveToCache(cacheKey, result, useCache.expirationTimeMs());

        return result;
    }

    private String getCacheKey(ProceedingJoinPoint joinPoint) {
        // Try to get HttpServletRequest from Spring context
        HttpServletRequest request = null;
        try {
            RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
            if (attributes != null && attributes instanceof ServletRequestAttributes) {
                request = ((ServletRequestAttributes) attributes).getRequest();
            }
        } catch (Exception ignored) {
            log.warn("Could not retrieve HttpServletRequest from RequestContextHolder");
        }

        return request != null
                ? request.getQueryString().trim().toLowerCase()
                : null;
    }
}
