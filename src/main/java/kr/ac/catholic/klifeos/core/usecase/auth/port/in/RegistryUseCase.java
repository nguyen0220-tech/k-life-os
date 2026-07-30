package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

import kr.ac.catholic.klifeos.core.command.RegistryCommand;

public interface RegistryUseCase {
    String execute(RegistryCommand command);
}
