package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateInfoCommand;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.UpdateInfoUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserProfilePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;

import java.util.Objects;

@UseCase
public class UpdateInfoService extends AbstractUpdateProfileService<UpdateInfoCommand>
        implements UpdateInfoUseCase {

    public UpdateInfoService(UserProfilePort profilePort) {
        super(profilePort);
    }

    @Override
    public String execute(Long userId, UpdateInfoCommand command) {

        return super.updateUserTemplate(userId, command);
    }

    @Override
    protected void updateData(User user, UpdateInfoCommand command) {
        user.setFirstName(command.getFirstName().trim().toUpperCase());
        user.setLastName(command.getLastName().trim().toUpperCase());
    }

    @Override
    protected boolean hasChanges(User user, UpdateInfoCommand command) {
        return !Objects.equals(user.getFirstName(), command.getFirstName())
                || !Objects.equals(user.getLastName(), command.getLastName());
    }
}
