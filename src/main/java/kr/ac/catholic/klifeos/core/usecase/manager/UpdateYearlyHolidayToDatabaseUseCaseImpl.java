package kr.ac.catholic.klifeos.core.usecase.manager;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.usecase.manager.port.in.UpdateYearlyHolidayToDatabaseUseCase;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;

@UseCase
@RequiredArgsConstructor
public class UpdateYearlyHolidayToDatabaseUseCaseImpl implements UpdateYearlyHolidayToDatabaseUseCase {
    private final HolidayPort holidayPort;

    @Override
    public String execute(Year year) {
        LocalDate firstYear = year.atDay(1);
        LocalDate lastYear = year.atDay(year.length());

        holidayPort.removeOldData(firstYear, lastYear);

        List<Holiday> newData = holidayPort.getHolidays(year);

        holidayPort.saveAll(newData);

        return "데이터 업데이트 성공";
    }
}
