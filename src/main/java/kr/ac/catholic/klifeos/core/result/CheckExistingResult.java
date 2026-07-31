package kr.ac.catholic.klifeos.core.result;

public record CheckExistingResult(
        boolean exist,
        String message
) {
}
