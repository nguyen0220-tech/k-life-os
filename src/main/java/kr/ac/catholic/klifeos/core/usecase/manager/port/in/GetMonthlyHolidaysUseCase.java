package kr.ac.catholic.klifeos.core.usecase.manager.port.in;

import kr.ac.catholic.klifeos.core.result.HolidayResult;

import java.time.YearMonth;
import java.util.Set;

public interface GetMonthlyHolidaysUseCase {
    Set<HolidayResult> execute(YearMonth yearMonth);
}
