package kr.ac.catholic.klifeos.core.usecase.profile;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.command.UpdateInfoCommand;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.UpdateInfoUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserProfilePort;

public class UpdateInfoUseCaseImpl extends AbstractUpdateUserUseCase<UpdateInfoCommand>
        implements UpdateInfoUseCase {

    public UpdateInfoUseCaseImpl(UserProfilePort profilePort) {
        super(profilePort);
    }

    @Override
    public String execute(Long userId, UpdateInfoCommand command) {

        return super.updateUserTemplate(userId, command);
    }

    @Override
    protected void updateData(User user, UpdateInfoCommand command) {
        user.setFirstName(command.getFirstName());
        user.setLastName(command.getLastName());
    }
}
