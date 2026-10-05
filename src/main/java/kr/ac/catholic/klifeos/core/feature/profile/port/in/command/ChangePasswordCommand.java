package kr.ac.catholic.klifeos.core.feature.profile.port.in.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class ChangePasswordCommand {
    private String oldPassword;
    private String newPassword;
    private String confirmPassword;
}
