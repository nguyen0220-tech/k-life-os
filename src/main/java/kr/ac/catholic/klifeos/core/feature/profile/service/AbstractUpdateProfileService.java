package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserProfilePort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class AbstractUpdateProfileService<C> {
    private final UserProfilePort profilePort;

    public String updateUserTemplate(Long userId, C command) {
        User user = profilePort.loadUserProfileById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!hasChanges(user, command)) {
            System.out.println("Nothing to update");
            return "success";
        }

        updateData(user, command);

        profilePort.saveProfile(user);

        return "success";
    }

    protected abstract void updateData(User user, C command);

    protected abstract boolean hasChanges(User user, C command);
}
