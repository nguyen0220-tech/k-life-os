package kr.ac.catholic.klifeos.core.usecase.port.in.auth;

import kr.ac.catholic.klifeos.core.usecase.command.RegistryCommand;

public interface RegistryUseCase {
    String execute(RegistryCommand command);
}
