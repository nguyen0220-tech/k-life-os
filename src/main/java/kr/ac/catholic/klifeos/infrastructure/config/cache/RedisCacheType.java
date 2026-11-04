package kr.ac.catholic.klifeos.infrastructure.config.cache;

import lombok.Getter;

@Getter
public enum RedisCacheType {
    USER_PROFILE("userProfile", 5 * 60),
    WORKING_CONTRACTS("workingContracts", 60 * 60),
    ;

    private final String cacheName;
    private final int expireAfterSeconds;

    RedisCacheType(String cacheName, int expireAfterSeconds) {
        this.cacheName = cacheName;
        this.expireAfterSeconds = expireAfterSeconds;
    }
}
