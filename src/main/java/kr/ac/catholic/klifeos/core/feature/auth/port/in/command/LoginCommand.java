package kr.ac.catholic.klifeos.core.feature.auth.port.in.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class LoginCommand {
    private String username;
    private String password;
    private String deviceId;
}
