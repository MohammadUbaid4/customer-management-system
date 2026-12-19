
package com.example.customermanagement.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.concurrent.ConcurrentMapCache;

import java.util.concurrent.Callable;

public class LoggingConcurrentMapCache extends ConcurrentMapCache {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingConcurrentMapCache.class);

    public LoggingConcurrentMapCache(String name) {
        super(name);
    }

    @Override
    public <T> T get(Object key, Callable<T> valueLoader) {

        T value = super.get(key, valueLoader);

        if (value != null) {
            logger.info(
                    "CACHE ACCESS - Cache: {}, Key: {}",
                    getName(), key
            );
        }

        return value;
    }
}
