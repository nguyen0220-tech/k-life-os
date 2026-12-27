package kr.ac.catholic.klifeos.infrastructure.config.cache;

import lombok.Getter;

@Getter
public enum RedisCacheType {
    USER_PROFILE("userProfile", 720),
    WORKING_CONTRACTS("workingContracts", 360),
    ;

    private final String cacheName;
    private final int expireAfterMinutes;

    RedisCacheType(String cacheName, int expireAfterMinutes) {
        this.cacheName = cacheName;
        this.expireAfterMinutes = expireAfterMinutes;
    }
}
