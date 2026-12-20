package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

public record WeekWorkSummaryResult(
        Long allowedWorkMinutes,
        long completedWorkMinutes,
        long plannedWorkMinutes) {
}
