package kr.ac.catholic.klifeos.core.feature.analysis.service.schedule;

import kr.ac.catholic.klifeos.core.domain.CourseTime;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.feature.analysis.mapper.ScheduleDayMapper;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScheduleDayFactory {
    private static final int START_PLUS_DAYS = 0;
    private static final int END_PLUS_DAYS = 7;
    private static final int PLUS_ONE_DAY = 1;

    private final ScheduleConflictAnalyzer scheduleConflictAnalyzer;

    public ScheduleDayFactory(ScheduleConflictAnalyzer scheduleConflictAnalyzer) {
        this.scheduleConflictAnalyzer = scheduleConflictAnalyzer;
    }

    public ScheduleAnalysisResult create(
            LocalDate weekStart,
            List<WorkRecord> records,
            List<CourseTime> courseTimes,
            LocalDate today
    ) {
        Map<LocalDate, List<WorkShift>> shiftsByDate = groupShiftsByDate(records, today);
        Map<DayOfWeek, List<CourseSession>> coursesByDay = groupCourseTimesByDay(courseTimes);

        // Build ScheduleDay cho 7 ngày
        List<ScheduleDay> days = new ArrayList<>();
        List<WorkShift> allShifts = new ArrayList<>();
        List<AlertResult> alerts = new ArrayList<>();

        for (int i = START_PLUS_DAYS; i < END_PLUS_DAYS; i++) {
            LocalDate date = weekStart.plusDays(i);
            DayOfWeek day = date.getDayOfWeek();

            List<CourseSession> courseSessions = coursesByDay.getOrDefault(day, List.of());

            List<WorkShift> shifts = shiftsByDate.getOrDefault(date, List.of());

            days.add(new ScheduleDay(date, day, courseSessions, shifts));

            allShifts.addAll(shifts);
        }

        // Kiểm tra conflict giữa WorkShift và CourseSession
        for (ScheduleDay scheduleDay : days) {
            LocalDate date = scheduleDay.date();
            DayOfWeek day = date.getDayOfWeek();

            List<AlertResult> workCourseConflict = scheduleConflictAnalyzer.analyzeWorkCourseConflict(
                    scheduleDay.shifts(),
                    scheduleDay.courses(),
                    date,
                    day
            );
            alerts.addAll(workCourseConflict);

            // Nếu ca làm qua ngày, kiểm tra thêm môn học ngày hôm sau
            List<WorkShift> overnightShifts = scheduleDay.shifts().stream()
                    .filter(WorkShift::isEndsNextDay)
                    .toList();

            if (!overnightShifts.isEmpty()) {
                LocalDate nextDate = date.plusDays(PLUS_ONE_DAY);

                List<CourseSession> nextDayCourses =
                        coursesByDay.getOrDefault(
                                nextDate.getDayOfWeek(),
                                List.of()
                        );

                List<AlertResult> overnightShiftCourseConflict = scheduleConflictAnalyzer.analyzeWorkCourseConflict(
                        overnightShifts,
                        nextDayCourses,
                        nextDate,
                        day
                );
                alerts.addAll(overnightShiftCourseConflict);
            }
        }

        // Kiểm tra conflict giữa tất cả WorkShift trong tuần
        List<AlertResult> worksConflict = scheduleConflictAnalyzer.analyzeWorksConflict(allShifts);
        alerts.addAll(worksConflict);

        return new ScheduleAnalysisResult(days, alerts);
    }

    private Map<LocalDate, List<WorkShift>> groupShiftsByDate(List<WorkRecord> records, LocalDate today) {
        Map<LocalDate, List<WorkShift>> shiftsByDate = new HashMap<>();

        for (WorkRecord record : records) {
            WorkShift shift = ScheduleDayMapper.toWorkShift(record, today);

            shiftsByDate
                    .computeIfAbsent(record.getWorkingDay(), key -> new ArrayList<>())
                    .add(shift);
        }

        return shiftsByDate;
    }

    private Map<DayOfWeek, List<CourseSession>> groupCourseTimesByDay(List<CourseTime> courseTimes) {
        Map<DayOfWeek, List<CourseSession>> coursesByDay = new HashMap<>();

        for (CourseTime courseTime : courseTimes) {
            CourseSession session = ScheduleDayMapper.toCourseSession(courseTime);

            coursesByDay
                    .computeIfAbsent(courseTime.getDayOfWeek(), key -> new ArrayList<>())
                    .add(session);
        }

        return coursesByDay;
    }

}
