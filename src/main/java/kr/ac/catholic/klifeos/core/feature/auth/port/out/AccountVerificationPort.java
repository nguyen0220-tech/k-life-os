package kr.ac.catholic.klifeos.core.feature.auth.port.out;

import kr.ac.catholic.klifeos.core.domain.AccountVerification;

import java.util.Optional;

public interface AccountVerificationPort {
    Optional<AccountVerification> findByCode(String code);

    void save(AccountVerification verification);

    Optional<AccountVerification> findByUserId(Long userId);

    void deleteById(Long id);
}
