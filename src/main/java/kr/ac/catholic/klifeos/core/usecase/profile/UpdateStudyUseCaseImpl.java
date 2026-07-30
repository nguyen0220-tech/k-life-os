package kr.ac.catholic.klifeos.core.usecase.profile;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.command.UpdateStudyCommand;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.UpdateStudyUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserProfilePort;

public class UpdateStudyUseCaseImpl extends AbstractUpdateUserUseCase<UpdateStudyCommand>
        implements UpdateStudyUseCase {
    public UpdateStudyUseCaseImpl(UserProfilePort profilePort) {
        super(profilePort);
    }

    @Override
    public String execute(Long userId, UpdateStudyCommand command) {
        return super.updateUserTemplate(userId, command);
    }

    @Override
    protected void updateData(User user, UpdateStudyCommand command) {
        user.setTopikLevel(command.getTopikLeve());
        user.setTopikExpire(command.getTopikExpire());
        user.setGpa(command.getGpa());
    }
}
