package kr.ac.catholic.klifeos.core.feature.auth.port.out;

import kr.ac.catholic.klifeos.core.domain.OAuth2Account;
import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;

import java.util.List;
import java.util.Optional;

public interface OAuth2AccountPort {
    Optional<OAuth2Account> getOAuth2AccountByProviderAndSub(OAuth2Provider provider, String sub);

    void save(OAuth2Account oAuth2Account);

    boolean existsByUserId(Long userId);

    List<OAuth2Account> getAllByUserIds(List<Long> ids);
}
