package kr.ac.catholic.klifeos.core.usecase.profile;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.command.UpdateVisaCommand;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.UpdateVisaUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserProfilePort;

import java.util.Objects;

@UseCase
public class UpdateVisaUseCaseImpl extends AbstractUpdateUserUseCase<UpdateVisaCommand>
        implements UpdateVisaUseCase {
    public UpdateVisaUseCaseImpl(UserProfilePort profilePort) {
        super(profilePort);
    }

    @Override
    public String execute(Long userId, UpdateVisaCommand command) {
        return super.updateUserTemplate(userId, command);
    }

    @Override
    protected void updateData(User user, UpdateVisaCommand command) {
        user.setVisa(command.getVisa());
        user.setVisaExpire(command.getVisaExpire());
        user.applyLanguageVisaDefaults(command.getVisa());
    }

    @Override
    protected boolean hasChanges(User user, UpdateVisaCommand command) {
        return !Objects.equals(user.getVisa(), command.getVisa())
                || !Objects.equals(user.getVisaExpire(), command.getVisaExpire());
    }
}
