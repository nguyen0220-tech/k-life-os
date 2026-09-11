package kr.ac.catholic.klifeos.core.usecase.manager;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.mapperdomain.HolidayDomainMapper;
import kr.ac.catholic.klifeos.core.result.HolidayResult;
import kr.ac.catholic.klifeos.core.usecase.manager.port.in.GetMonthlyHolidaysUseCase;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Set;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetMonthlyHolidaysUseCaseImpl implements GetMonthlyHolidaysUseCase {
    private final HolidayPort holidayPort;

    @Override
    public Set<HolidayResult> execute(YearMonth yearMonth) {
        LocalDate firstMonth = yearMonth.atDay(1);
        LocalDate lastMonth = yearMonth.atEndOfMonth();
        return holidayPort.getHolidaysFromDB(firstMonth, lastMonth).stream()
                .map(HolidayDomainMapper::toHolidayResult)
                .collect(Collectors.toSet());
    }
}
