package kr.ac.catholic.klifeos.core.feature.working.service.strategy;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

public class UnknownProgramStrategy implements CalculateAllowedWorkingTimeHandler {
    @Override
    public ProgramType getProgramType() {
        return ProgramType.UNKNOWN;
    }

    @Override
    public Long calculateAllowedTimes(CalculateWorkingHoursCommand command) {
        return null;
    }
}
