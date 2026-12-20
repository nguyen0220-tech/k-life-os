
package kr.ac.catholic.klifeos.core.feature.analysis.service.alert;

import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.*;

import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class AlertFactory {

    private static final Locale KOREAN_LOCALE = Locale.KOREA;

    private static final int DOCUMENT_EXPIRY_WARNING_DAYS = 90;
    private static final double NEAR_LIMIT_THRESHOLD = 0.8;
    private static final double MINUTES_PER_HOUR = 60.0;


    private static final DateTimeFormatter ALERT_DATE_FORMATTER =
            DateTimeFormatter.ofPattern("MM월 dd일", KOREAN_LOCALE);

    private static final String WORK_COURSE_CONFLICT_MESSAGE =
            "%s: [%s] %s~%s 근무와 [%s] %s~%s 수업 시간이 겹칩니다. 일정을 확인해 주세요.";

    private static final String WORK_SHIFT_CONFLICT_MESSAGE =
            "%s [%s] %s~%s 근무와 [%s] %s~%s 근무 시간이 겹칩니다. 일정을 확인해 주세요.";

    private static final String VISA_EXPIRING_MESSAGE =
            "체류기간 만료일까지 %d일 남았습니다. 체류기간 연장 여부를 확인해 주세요.";

    private static final String TOPIK_EXPIRING_MESSAGE =
            "TOPIK 성적 유효기간 만료일까지 %d일 남았습니다. 갱신 일정을 확인해 주세요.";

    private static final String OVER_WORK_LIMIT_MESSAGE =
            "주간 근무 허용 시간(%.1f시간)을 초과했습니다. 현재 %.1f시간 근무했습니다.";

    private static final String NEAR_WORK_LIMIT_MESSAGE =
            "주간 근무 허용 시간(%.1f시간)에 가까워지고 있습니다. 현재 %.1f시간 근무했습니다.";

    public void addAlerts(
            List<AlertResult> alerts,
            Long visaRemainingDays,
            Long topikRemainingDays,
            WeekWorkSummaryResult summary) {

        addDocumentAlerts(alerts, visaRemainingDays, topikRemainingDays);
        addWorkLimitAlerts(alerts, summary);
    }

    public AlertResult createWorkShiftCourseConflictAlert(
            DayOfWeek day,
            WorkShift workShift,
            CourseSession courseSession) {

        String message = String.format(
                WORK_COURSE_CONFLICT_MESSAGE,
                day.getDisplayName(TextStyle.FULL, KOREAN_LOCALE),
                workShift.getWorkPlace(),
                workShift.getStartTime(),
                workShift.getEndTime(),
                courseSession.courseName(),
                courseSession.startTime(),
                courseSession.endTime()
        );

        return new AlertResult(
                AlertCode.SHIFT_COURSE_CONFLICT,
                AlertSeverity.CRITICAL,
                message,
                workShift.getContractId()
        );
    }

    public AlertResult createWorkShiftsConflictAlert(
            WorkShift shift1,
            WorkShift shift2) {

        String message = String.format(
                WORK_SHIFT_CONFLICT_MESSAGE,
                shift1.getWorkingDay().format(ALERT_DATE_FORMATTER),
                shift1.getWorkPlace(),
                shift1.getStartTime(),
                shift1.getEndTime(),
                shift2.getWorkPlace(),
                shift2.getStartTime(),
                shift2.getEndTime()
        );

        return new AlertResult(
                AlertCode.SHIFT_CONFLICT,
                AlertSeverity.WARNING,
                message,
                null
        );
    }

    private void addDocumentAlerts(
            List<AlertResult> alerts,
            Long visaRemainingDays,
            Long topikRemainingDays) {

        if (visaRemainingDays != null) {
            if (isExpiringSoon(visaRemainingDays)) {
                alerts.add(new AlertResult(
                        AlertCode.VISA_EXPIRING,
                        AlertSeverity.CRITICAL,
                        String.format(VISA_EXPIRING_MESSAGE, visaRemainingDays),
                        null
                ));
            }
        }

        if (topikRemainingDays != null) {
            if (isExpiringSoon(topikRemainingDays)) {
                alerts.add(new AlertResult(
                        AlertCode.TOPIK_EXPIRING,
                        AlertSeverity.WARNING,
                        String.format(TOPIK_EXPIRING_MESSAGE, topikRemainingDays),
                        null
                ));
            }
        }
    }

    private boolean isExpiringSoon(long remainingDays) {
        return remainingDays >= 0
                && remainingDays <= DOCUMENT_EXPIRY_WARNING_DAYS;
    }

    private void addWorkLimitAlerts(
            List<AlertResult> alerts,
            WeekWorkSummaryResult summary
    ) {
        Long allowed = summary.allowedWorkMinutes();

        if (allowed == null || allowed <= 0) {
            return;
        }

        long completed = summary.completedWorkMinutes();

        double completedHours = completed / MINUTES_PER_HOUR;
        double allowedHours = allowed / MINUTES_PER_HOUR;

        if (completed > allowed) {
            alerts.add(new AlertResult(
                    AlertCode.OVER_WORK_LIMIT,
                    AlertSeverity.CRITICAL,
                    String.format(
                            KOREAN_LOCALE,
                            OVER_WORK_LIMIT_MESSAGE,
                            allowedHours,
                            completedHours
                    ),
                    null
            ));
        } else if (completed >= allowed * NEAR_LIMIT_THRESHOLD) {
            alerts.add(new AlertResult(
                    AlertCode.NEAR_WORK_LIMIT,
                    AlertSeverity.WARNING,
                    String.format(
                            KOREAN_LOCALE,
                            NEAR_WORK_LIMIT_MESSAGE,
                            allowedHours,
                            completedHours
                    ),
                    null
            ));
        }
    }
}
