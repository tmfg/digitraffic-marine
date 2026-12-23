package fi.livi.digitraffic.meri.config;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Role;

import com.github.benmanes.caffeine.cache.Caffeine;

// This doesn't need to be processed or e.g. proxied, so marking it as infrastructure role
@Role(BeanDefinition.ROLE_INFRASTRUCTURE)
@Configuration
@EnableCaching
public class MarineCacheConfiguration {
    public static final String CACHE_ALLOWED_MMSI = "allowedMmsis";

    @Bean(name = CACHE_ALLOWED_MMSI)
    public CaffeineCache cacheAllowedMmsis(@Value("${cache.allowedMmsis}") final long durationMs) {
        return createCache(CACHE_ALLOWED_MMSI, durationMs);
    }

    private static CaffeineCache createCache(final String cacheName, final long expireAfterWriteMs) {
        return new CaffeineCache(cacheName,
            Caffeine.newBuilder()
                .expireAfterWrite(expireAfterWriteMs, TimeUnit.MILLISECONDS)
                .recordStats()
                .build());
    }
}
