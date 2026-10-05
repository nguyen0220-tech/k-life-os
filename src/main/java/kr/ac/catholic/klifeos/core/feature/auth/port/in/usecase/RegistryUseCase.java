package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.RegistryCommand;

public interface RegistryUseCase {
    String execute(RegistryCommand command);
}
