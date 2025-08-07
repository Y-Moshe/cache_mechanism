package com.moshe.cache_mechanism.Annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom annotation for automatic caching of method results.
 * When applied to a method, the result will be cached automatically
 * using the provided expiration time.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface UseCache {
    
    /**
     * Cache expiration time in milliseconds.
     * Default is 60000ms (1 minute).
     * 
     * @return expiration time in milliseconds
     */
    long expirationTimeMs() default 60000L;
}
