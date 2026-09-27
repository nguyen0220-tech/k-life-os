package kr.ac.catholic.klifeos.core.command;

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
