package kr.ac.catholic.klifeos.core.feature.analysis.service.schedule;

import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.AlertResult;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.CourseSession;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.WorkShift;
import kr.ac.catholic.klifeos.core.feature.analysis.service.alert.AlertFactory;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ScheduleConflictAnalyzer {
    private static final int PLUS_ONE_DAY = 1;

    private final AlertFactory alertFactory;

    public ScheduleConflictAnalyzer(AlertFactory alertFactory) {
        this.alertFactory = alertFactory;
    }

    public List<AlertResult> analyzeWorkCourseConflict(
            List<WorkShift> workShifts,
            List<CourseSession> courseSessions,
            LocalDate courseDate,
            DayOfWeek day) {

        List<AlertResult> results = new ArrayList<>();

        for (WorkShift workShift : workShifts) {
            for (CourseSession courseSession : courseSessions) {
                if (!workShift.isConflictCourse() &&
                        isWorkCourseOverlap(
                                courseSession,
                                courseDate,
                                workShift
                        )) {
                    workShift.setConflictCourse(true);

                    results.add(alertFactory.createWorkShiftCourseConflictAlert(
                            day, workShift, courseSession
                    ));
                    break;
                }
            }
        }

        return results;
    }

    private boolean isWorkCourseOverlap(
            CourseSession courseSession,
            LocalDate courseDate,
            WorkShift workShift
    ) {
        LocalDateTime courseStart = courseDate.atTime(courseSession.startTime());

        LocalDateTime courseEnd = courseDate.atTime(courseSession.endTime());

        LocalDateTime workStart = workShift.getWorkingDay().atTime(workShift.getStartTime());

        LocalDateTime workEnd =
                workShift.getWorkingDay()
                        .plusDays(workShift.isEndsNextDay() ? PLUS_ONE_DAY : 0)
                        .atTime(workShift.getEndTime());

        return isOverlap(courseStart, courseEnd, workStart, workEnd);
    }

    public List<AlertResult> analyzeWorksConflict(List<WorkShift> shifts) {
        List<AlertResult> results = new ArrayList<>();

        for (int i = 0; i < shifts.size(); i++) {
            for (int j = i + 1; j < shifts.size(); j++) {
                WorkShift shift1 = shifts.get(i);
                WorkShift shift2 = shifts.get(j);

                if (isWorkTimeOverlap(shift1, shift2)) {
                    shift1.setConflictShift(true);
                    shift2.setConflictShift(true);

                    results.add(alertFactory.createWorkShiftsConflictAlert(
                            shift1, shift2
                    ));
                }
            }
        }

        return results;
    }

    private boolean isWorkTimeOverlap(
            WorkShift shift1,
            WorkShift shift2
    ) {
        LocalDateTime start1 =
                shift1.getWorkingDay().atTime(shift1.getStartTime());

        LocalDateTime end1 =
                shift1.getWorkingDay()
                        .plusDays(shift1.isEndsNextDay() ? PLUS_ONE_DAY : 0)
                        .atTime(shift1.getEndTime());

        LocalDateTime start2 =
                shift2.getWorkingDay().atTime(shift2.getStartTime());

        LocalDateTime end2 = shift2.getWorkingDay()
                .plusDays(shift2.isEndsNextDay() ? PLUS_ONE_DAY : 0)
                .atTime(shift2.getEndTime());

        return isOverlap(start1, end1, start2, end2);
    }

    private boolean isOverlap(
            LocalDateTime start1, LocalDateTime end1,
            LocalDateTime start2, LocalDateTime end2) {

        return start1.isBefore(end2) && start2.isBefore(end1);
    }
}
