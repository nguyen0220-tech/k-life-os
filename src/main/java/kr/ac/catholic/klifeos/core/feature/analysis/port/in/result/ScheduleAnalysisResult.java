package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

import java.util.List;

public record ScheduleAnalysisResult(
        List<ScheduleDay> days,
        List<AlertResult> alerts
) {
}
