package kr.ac.catholic.klifeos.core.usecase.manager.port.out;

import kr.ac.catholic.klifeos.core.domain.Holiday;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Set;

public interface HolidayPort {
    List<Holiday> getHolidays(Year year);

    void removeOldData(LocalDate firstYear, LocalDate lastYear);

    void saveAll(List<Holiday> newData);

    Set<Holiday> getHolidaysFromDB(LocalDate firstMonth, LocalDate lastMonth);
}
