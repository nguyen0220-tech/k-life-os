package kr.ac.catholic.klifeos.core.usecase.auth.port.out;

import kr.ac.catholic.klifeos.core.domain.User;

import java.util.Optional;

public interface AuthenticationPort {
    Optional<User> loadUserUsername(String username);

    Optional<User> findByUsernameAndEmail(String username, String email);

    Optional<User> getUserByEmail(String email);

    void updateAccountStatus(User user);

    boolean existingByUsername(String username);

    boolean existingByEmail(String email);

    boolean existingByPhone(String phone);
}
