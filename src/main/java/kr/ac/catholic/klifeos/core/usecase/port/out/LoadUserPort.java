package kr.ac.catholic.klifeos.core.usecase.port.out;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.wrapper.PageResult;

import java.util.Optional;

public interface LoadUserPort {
    PageResult<User> getAll(int page, int size);

    Optional<User> getById(Long id);

    Optional<User> getByUsername(String username);

    Optional<User> loadUserUsername(String username);

    User save(User user);

    User getReferenceById(Long userId);
}
