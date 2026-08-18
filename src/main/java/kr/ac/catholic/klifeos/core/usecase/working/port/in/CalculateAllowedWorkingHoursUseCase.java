package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;

public interface CalculateAllowedWorkingHoursUseCase {
    int execute(CalculateWorkingHoursCommand command);
}
