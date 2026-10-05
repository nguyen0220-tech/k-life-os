package kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.HolidayResult;

import java.time.YearMonth;
import java.util.Set;

public interface GetMonthlyHolidaysUseCase {
    Set<HolidayResult> execute(YearMonth yearMonth);
}
