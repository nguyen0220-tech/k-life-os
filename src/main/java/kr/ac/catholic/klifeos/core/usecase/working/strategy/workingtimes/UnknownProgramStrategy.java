package kr.ac.catholic.klifeos.core.usecase.working.strategy.workingtimes;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

public class UnknownProgramStrategy implements CalculateAllowedWorkingTimeHandler {
    @Override
    public ProgramType getProgramType() {
        return ProgramType.UNKNOWN;
    }

    @Override
    public long calculateAllowedTimes(CalculateWorkingHoursCommand command) {
        return 0;
    }
}
