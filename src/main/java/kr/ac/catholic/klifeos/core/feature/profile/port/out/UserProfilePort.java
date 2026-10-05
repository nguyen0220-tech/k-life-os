package kr.ac.catholic.klifeos.core.feature.profile.port.out;

import kr.ac.catholic.klifeos.core.domain.User;

import java.util.Optional;

public interface UserProfilePort {
    Optional<User> loadUserProfileById(Long userId);

    void saveProfile(User user);

}
