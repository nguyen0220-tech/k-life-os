package kr.ac.catholic.klifeos.core.result;

public record WeeklyWokHoursResult(
        long allowedWorkMinutes,
        long totalWorkMinutes,
        String timeStatus
) {
}
