package kr.ac.catholic.klifeos.core.feature.working.port.in.result;

public record WeeklyWokHoursResult(
        long allowedWorkMinutes,
        long totalWorkMinutes,
        String timeStatus
) {
}
