package kr.ac.catholic.klifeos.core.usecase.parttime.strategy;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

//어학당
public class LanguageProgramVisaStrategy implements CalculateAllowedWorkingHoursHandler {
    private static final int TOPIK_CONDITION = 2;
    private static final int MAX_HOURS = 20;
    private static final int PENALTY_HOURS = 10;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.LANGUAGE;
    }

    @Override
    public int calculateAllowedHours(CalculateWorkingHoursCommand command) {

        return command.getTopikLevel().getValue() >= TOPIK_CONDITION ? MAX_HOURS : PENALTY_HOURS;
    }
}
