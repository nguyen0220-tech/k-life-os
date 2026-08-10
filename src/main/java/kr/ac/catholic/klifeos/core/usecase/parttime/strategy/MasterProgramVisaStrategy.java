package kr.ac.catholic.klifeos.core.usecase.parttime.strategy;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

//대학원
public class MasterProgramVisaStrategy implements CalculateAllowedWorkingHoursHandler {
    private static final int TOPIK_CONDITION = 4;

    private static final int MAX_HOURS = 30;
    private static final int PENALTY_HOURS = 15;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.MASTER;
    }

    @Override
    public int calculateAllowedHours(CalculateWorkingHoursCommand command) {

        return command.getTopikLevel().getValue() >= TOPIK_CONDITION ? MAX_HOURS : PENALTY_HOURS;
    }
}
