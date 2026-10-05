package kr.ac.catholic.klifeos.core.feature.manager.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.UpdateYearlyHolidayToDatabaseUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.HolidayPort;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;

@UseCase
@RequiredArgsConstructor
public class UpdateYearlyHolidayToDatabaseService implements UpdateYearlyHolidayToDatabaseUseCase {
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
