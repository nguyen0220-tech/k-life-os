package kr.ac.catholic.klifeos.core.usecase.profile.port.out;

import kr.ac.catholic.klifeos.core.domain.User;

import java.util.Optional;

public interface UserProfilePort {
    Optional<User> loadUserProfileById(Long userId);

    User getReferenceById(Long userId);

    void saveProfile(User user);

}
