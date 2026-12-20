package kr.ac.catholic.klifeos.core.feature.analysis.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.analysis.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.WeekSchedule;

public interface AnalyseWeekScheduleUseCase {
    WeekSchedule execute(CalculateWorkingHoursCommand command);
}
