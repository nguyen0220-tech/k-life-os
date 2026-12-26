package kr.ac.catholic.klifeos.adapter.out.persistence.auth;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataOAuth2AccountRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper.OAuth2AccountMapper;
import kr.ac.catholic.klifeos.core.domain.OAuth2Account;
import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.OAuth2AccountPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OAuth2AccountPersistenceAdapter implements OAuth2AccountPort {
    private final SDataOAuth2AccountRepository oAuth2AccountRepository;

    @Override
    public Optional<OAuth2Account> getOAuth2AccountByProviderAndSub(OAuth2Provider provider, String sub) {
        return oAuth2AccountRepository.findOAuthAccountWithUserByProviderAndProviderId(provider, sub)
                .map(OAuth2AccountMapper::toDomain);
    }

    @Override
    public void save(OAuth2Account oAuth2Account) {
        oAuth2AccountRepository.save(
                OAuth2AccountMapper.toEntity(oAuth2Account)
        );
    }

    @Override
    public boolean existsByUserId(Long userId) {
        return oAuth2AccountRepository.existsByUser_Id(userId);
    }

    @Override
    public List<OAuth2Account> getAllByUserIds(List<Long> ids) {
        return oAuth2AccountRepository.findAllByUserIds(ids).stream()
                .map(OAuth2AccountMapper::toDomainNonUser)
                .toList();
    }
}
