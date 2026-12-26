package kr.ac.catholic.klifeos.adapter.out.security;

import lombok.Getter;

@Getter
public enum RedisKeyPrefix {
    AUTH_FIND_USERNAME("auth:find-username:"),
    AUTH_FIND_PASSWORD("auth:find-password:"),
    BLACK_LIST("blacklist:user:"),
    AVATAR_URL("userProfile:avatar:"),
    OAUTH2_LINKED("userProfile:oauth2Linked:");

    private final String prefix;

    RedisKeyPrefix(String prefix) {
        this.prefix = prefix;
    }
}
