package kr.ac.catholic.klifeos.core.usecase.manager.port.in;

import java.time.Year;

public interface UpdateYearlyHolidayToDatabaseUseCase {
    String execute(Year year);
}
