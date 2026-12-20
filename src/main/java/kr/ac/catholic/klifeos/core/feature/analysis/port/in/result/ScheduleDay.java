package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

public record ScheduleDay(
        LocalDate date,
        DayOfWeek dayOfWeek,
        List<CourseSession> courses,
        List<WorkShift> shifts
) {
}
