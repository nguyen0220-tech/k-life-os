package kr.ac.catholic.klifeos.core.usecase.port.out;

import kr.ac.catholic.klifeos.core.domain.AccountVerifyToken;

import java.util.Optional;

public interface AccountVerifyTokenPort {
    AccountVerifyToken findByToken(String token);

    void save(AccountVerifyToken verifyToken);

    Optional<AccountVerifyToken> findByUserId(Long userId);

    void deleteById(Long id);
}
