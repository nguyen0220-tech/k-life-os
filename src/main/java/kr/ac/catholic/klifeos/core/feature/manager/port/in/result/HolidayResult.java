package kr.ac.catholic.klifeos.core.feature.manager.port.in.result;

import java.time.LocalDate;

public record HolidayResult(
        String dateName,
        LocalDate date
) {
}
