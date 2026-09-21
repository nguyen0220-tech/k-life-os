package kr.ac.catholic.klifeos.core.usecase.working.strategy.workingtimes;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

public interface CalculateAllowedWorkingTimeHandler {
    ProgramType getProgramType();

    long calculateAllowedTimes(CalculateWorkingHoursCommand command);
}
