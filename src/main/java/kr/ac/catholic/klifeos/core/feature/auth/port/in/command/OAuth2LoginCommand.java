package kr.ac.catholic.klifeos.core.feature.auth.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;

public record OAuth2LoginCommand(
        OAuth2Provider provider,
        String providerId,
        String email,
        String givenName,
        String familyName,
        String picture,
        String phoneNumber) {
}