package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WeeklyWokHoursResult;

public interface CalculateAllowedWorkingHoursUseCase {
    WeeklyWokHoursResult execute(CalculateWorkingHoursCommand command);
}
