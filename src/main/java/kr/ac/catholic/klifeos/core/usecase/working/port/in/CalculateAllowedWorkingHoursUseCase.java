package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.result.WeeklyWokHoursResult;

public interface CalculateAllowedWorkingHoursUseCase {
    WeeklyWokHoursResult execute(CalculateWorkingHoursCommand command);
}
