package kr.ac.catholic.klifeos.core.feature.manager.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.feature.manager.mapper.HolidayDomainMapper;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.HolidayResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.GetMonthlyHolidaysUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.HolidayPort;
import lombok.RequiredArgsConstructor;

import java.time.Year;
import java.time.YearMonth;
import java.util.Set;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetMonthlyHolidaysService implements GetMonthlyHolidaysUseCase {
    private final HolidayPort holidayPort;

    @Override
    public Set<HolidayResult> execute(YearMonth yearMonth) {
        return holidayPort.getHolidaysByYear(Year.from(yearMonth)).stream()
                .map(HolidayDomainMapper::toHolidayResult)
                .collect(Collectors.toSet());
    }
}
