package kr.ac.catholic.klifeos.adapter.out.persistence;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.AccountVerifyTokenJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.mapper.AccountVerifyTokenMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataAccountVerifyTokenRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataUserRepository;
import kr.ac.catholic.klifeos.core.domain.AccountVerifyToken;
import kr.ac.catholic.klifeos.core.usecase.port.out.AccountVerifyTokenPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AccountVerifyTokenPortPersistenceAdapter implements AccountVerifyTokenPort {
    private final SDataAccountVerifyTokenRepository verifyTokenRepository;
    private final SDataUserRepository userRepository;

    @Override
    public AccountVerifyToken findByToken(String token) {
        AccountVerifyTokenJpaEntity entity = verifyTokenRepository.findByVerifyTokenWithUser(token);

        return AccountVerifyTokenMapper.toDomain(entity);
    }

    @Override
    public void save(AccountVerifyToken verifyToken) {
        AccountVerifyTokenJpaEntity entity = AccountVerifyTokenMapper.toEntity(verifyToken);
        UserJpaEntity user = userRepository.getReferenceById(verifyToken.getUser().getId());
        entity.setUser(user);

        verifyTokenRepository.save(entity);
    }

    @Override
    public Optional<AccountVerifyToken> findByUserId(Long userId) {
        return verifyTokenRepository.findByUserId(userId)
                .map(AccountVerifyTokenMapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        verifyTokenRepository.deleteByIdCustom(id);
    }
}
