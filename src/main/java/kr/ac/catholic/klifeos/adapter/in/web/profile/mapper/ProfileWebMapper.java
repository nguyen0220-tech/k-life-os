package kr.ac.catholic.klifeos.adapter.in.web.profile.mapper;

import kr.ac.catholic.klifeos.adapter.in.web.profile.dto.ChangePasswordRequest;
import kr.ac.catholic.klifeos.adapter.in.web.profile.dto.UpdateStudyRequest;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.ChangePasswordCommand;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateStudyCommand;

public class ProfileWebMapper {
    public static UpdateStudyCommand toUpdateStudyCommand(UpdateStudyRequest request) {

        return new UpdateStudyCommand(
                request.getTopikLevel(),
                request.getTopikExpire(),
                request.getGpa(),
                request.getAcademicYear(),
                request.getCertifiedUniversity());
    }

    public static ChangePasswordCommand toChangePasswordCommand(ChangePasswordRequest request) {
        return new ChangePasswordCommand(
                request.getOldPassword(),
                request.getNewPassword(),
                request.getConfirmPassword()
        );
    }
}
