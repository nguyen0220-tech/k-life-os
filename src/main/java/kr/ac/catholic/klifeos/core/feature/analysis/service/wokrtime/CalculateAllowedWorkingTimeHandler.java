package kr.ac.catholic.klifeos.core.feature.analysis.service.wokrtime;

import kr.ac.catholic.klifeos.core.feature.analysis.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

public interface CalculateAllowedWorkingTimeHandler {
    ProgramType getProgramType();

    Long calculateAllowedTimes(CalculateWorkingHoursCommand command);
}
