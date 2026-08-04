package kr.ac.catholic.klifeos.core.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class ResetPasswordCommand {
    private String resetToken;
    private String newPassword;
    private String newPasswordConfirm;
}
