package kr.ac.catholic.klifeos.core.usecase.working.strategy.workinghours;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

public class UnknownProgramStrategy implements CalculateAllowedWorkingHoursHandler {
    @Override
    public ProgramType getProgramType() {
        return ProgramType.UNKNOWN;
    }

    @Override
    public int calculateAllowedHours(CalculateWorkingHoursCommand command) {
        return 0;
    }
}
