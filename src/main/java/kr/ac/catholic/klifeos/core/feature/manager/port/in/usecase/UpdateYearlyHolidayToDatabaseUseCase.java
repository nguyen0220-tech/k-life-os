package kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase;

import java.time.Year;

public interface UpdateYearlyHolidayToDatabaseUseCase {
    String execute(Year year);
}
