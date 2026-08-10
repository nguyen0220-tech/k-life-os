package kr.ac.catholic.klifeos.core.usecase.parttime.strategy;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

//대학교
public class BachelorProgramVisaStrategy implements CalculateAllowedWorkingHoursHandler {
    private static final int TOPIK_CONDITION = 3;
    private static final int MAX_HOURS = 25;
    private static final int PENALTY_HOURS = 10;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.BACHELOR;
    }

    @Override
    public int calculateAllowedHours(CalculateWorkingHoursCommand command) {

        return command.getTopikLevel().getValue() >= TOPIK_CONDITION ? MAX_HOURS : PENALTY_HOURS;
    }
}
