package kr.ac.catholic.klifeos.core.usecase.manager;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.manager.port.in.GetYearlyHolidayUseCase;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import lombok.RequiredArgsConstructor;

import java.time.Year;
import java.util.List;

@UseCase
@RequiredArgsConstructor
public class GetYearlyHolidayUseCaseImpl implements GetYearlyHolidayUseCase {
    private final HolidayPort holidayPort;

    @Override
    public List<Holiday> execute(Year year) {
        List<Holiday> holidays = holidayPort.getHolidays(year);
        if (holidays.isEmpty()) {
            throw new ResourceNotFoundException("데이터를 불러오지 못했습니다");
        }

        return holidays;
    }
}
