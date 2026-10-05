package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateStudyCommand;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.UpdateStudyUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserProfilePort;

import java.util.Objects;


@UseCase
public class UpdateStudyService extends AbstractUpdateProfileService<UpdateStudyCommand>
        implements UpdateStudyUseCase {
    public UpdateStudyService(UserProfilePort profilePort) {
        super(profilePort);
    }

    @Override
    public String execute(Long userId, UpdateStudyCommand command) {
        return super.updateUserTemplate(userId, command);
    }

    @Override
    protected void updateData(User user, UpdateStudyCommand command) {
        user.validateGpaAndAcademicYearByVisa(user.getVisa(), command.getGpa(), command.getAcademicYear());
        user.setTopikLevel(command.getTopikLeve());
        user.updateTopikExpiration(command.getTopikLeve(), command.getTopikExpire());
        user.setGpaByVisa(user.getVisa(), command.getGpa());
        if (command.getAcademicYear() != null) {
            user.setAcademicYear(command.getAcademicYear());
        }

        if (command.getCertifiedUniversity() != null) {
            user.setCertifiedUniversity(command.getCertifiedUniversity());
        }
    }

    @Override
    protected boolean hasChanges(User user, UpdateStudyCommand command) {
        return !Objects.equals(user.getTopikLevel(), command.getTopikLeve())
                || !Objects.equals(user.getTopikExpire(), command.getTopikExpire())
                || !Objects.equals(user.getGpa(), command.getGpa())
                || !Objects.equals(user.getAcademicYear(), command.getAcademicYear())
                || !Objects.equals(user.getCertifiedUniversity(), command.getCertifiedUniversity());
    }
}
