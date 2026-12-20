package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

public record AlertResult(
        AlertCode code,
        AlertSeverity severity,
        String message,
        Long contractId
) {
}
