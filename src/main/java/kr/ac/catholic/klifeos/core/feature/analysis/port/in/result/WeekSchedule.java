package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

import java.time.LocalDate;
import java.util.List;

public record WeekSchedule(
        LocalDate today,
        LocalDate weekStart,
        LocalDate weekEnd,
        WeekWorkSummaryResult workSummary,
        List<ScheduleDay> days,
        List<AlertResult> alerts
) {
}
