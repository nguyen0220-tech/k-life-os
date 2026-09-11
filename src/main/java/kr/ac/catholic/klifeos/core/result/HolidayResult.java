package kr.ac.catholic.klifeos.core.result;

import java.time.LocalDate;

public record HolidayResult(
        String dateName,
        LocalDate date
) {
}
