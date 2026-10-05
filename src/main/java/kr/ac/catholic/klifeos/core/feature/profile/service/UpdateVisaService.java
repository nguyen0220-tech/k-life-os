package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateVisaCommand;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.UpdateVisaUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserProfilePort;

import java.util.Objects;

@UseCase
public class UpdateVisaService extends AbstractUpdateProfileService<UpdateVisaCommand>
        implements UpdateVisaUseCase {
    public UpdateVisaService(UserProfilePort profilePort) {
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
