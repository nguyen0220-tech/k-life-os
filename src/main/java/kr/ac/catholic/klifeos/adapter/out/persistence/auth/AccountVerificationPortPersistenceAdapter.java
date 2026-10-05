package kr.ac.catholic.klifeos.adapter.out.persistence.auth;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.AccountVerificationJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.UserJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper.AccountVerificationMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataAccountVerificationRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataUserRepository;
import kr.ac.catholic.klifeos.core.domain.AccountVerification;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.AccountVerificationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AccountVerificationPortPersistenceAdapter implements AccountVerificationPort {
    private final SDataAccountVerificationRepository verificationRepository;
    private final SDataUserRepository userRepository;

    @Override
    public Optional<AccountVerification> findByCode(String code) {
        return verificationRepository.findByCodeWithUser(code)
                .map(AccountVerificationMapper::toDomain);
    }

    @Override
    public void save(AccountVerification verification) {
        AccountVerificationJpaEntity entity = AccountVerificationMapper.toEntity(verification);
        UserJpaEntity user = userRepository.getReferenceById(verification.getUser().getId());
        entity.setUser(user);

        verificationRepository.save(entity);
    }

    @Override
    public Optional<AccountVerification> findByUserId(Long userId) {
        return verificationRepository.findByUserId(userId)
                .map(AccountVerificationMapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        verificationRepository.deleteByIdCustom(id);
    }
}
