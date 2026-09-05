package kr.ac.catholic.klifeos.core.usecase.working.strategy.workinghours;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

public interface CalculateAllowedWorkingHoursHandler {
    ProgramType getProgramType();

    int calculateAllowedHours(CalculateWorkingHoursCommand command);
}
