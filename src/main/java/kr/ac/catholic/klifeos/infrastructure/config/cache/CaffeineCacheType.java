package kr.ac.catholic.klifeos.infrastructure.config.cache;

import lombok.Getter;

@Getter
public enum CaffeineCacheType {

    // Tên cache, TTL (min), Max size (số lượng bản ghi tối đa)
    HOLIDAYS("hot_products", 60, 1000);

    private final String cacheName;
    private final long expireAfterMinutes;
    private final long maxSize;

    CaffeineCacheType(String cacheName, long expireAfterMinutes, long maxSize) {
        this.cacheName = cacheName;
        this.expireAfterMinutes = expireAfterMinutes;
        this.maxSize = maxSize;
    }
}