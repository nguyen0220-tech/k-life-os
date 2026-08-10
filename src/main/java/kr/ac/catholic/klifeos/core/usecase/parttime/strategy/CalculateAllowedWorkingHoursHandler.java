package kr.ac.catholic.klifeos.core.usecase.parttime.strategy;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

public interface CalculateAllowedWorkingHoursHandler {
    ProgramType getProgramType();

    int calculateAllowedHours(CalculateWorkingHoursCommand command);
}
