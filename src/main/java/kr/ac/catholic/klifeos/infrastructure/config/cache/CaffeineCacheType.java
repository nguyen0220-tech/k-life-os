package kr.ac.catholic.klifeos.infrastructure.config.cache;

import lombok.Getter;

@Getter
public enum CaffeineCacheType {

    // Tên cache, TTL (min), Max size (số lượng bản ghi tối aaa)
    HOLIDAYS("holidays", 480, 1000);

    private final String cacheName;
    private final long expireAfterHours;
    private final long maxSize;

    CaffeineCacheType(String cacheName, long expireAfterHours, long maxSize) {
        this.cacheName = cacheName;
        this.expireAfterHours = expireAfterHours;
        this.maxSize = maxSize;
    }
}