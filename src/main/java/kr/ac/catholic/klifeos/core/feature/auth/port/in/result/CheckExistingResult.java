package kr.ac.catholic.klifeos.core.feature.auth.port.in.result;

public record CheckExistingResult(
        boolean exist,
        String message
) {
}
