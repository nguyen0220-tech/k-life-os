package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.OAuth2LoginCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.AuthResult;

public interface OAuth2LoginUseCase {
    AuthResult execute(OAuth2LoginCommand command, String deviceId);
}
