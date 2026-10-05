package kr.ac.catholic.klifeos.core.feature.working.service.strategy;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

public interface CalculateAllowedWorkingTimeHandler {
    ProgramType getProgramType();

    long calculateAllowedTimes(CalculateWorkingHoursCommand command);
}
