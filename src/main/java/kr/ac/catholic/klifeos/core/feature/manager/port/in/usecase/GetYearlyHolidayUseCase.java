package kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase;

import kr.ac.catholic.klifeos.core.domain.Holiday;

import java.time.Year;
import java.util.List;

/*
    관리자가 open-api 불러 조회나 관리
 */
public interface GetYearlyHolidayUseCase {
    List<Holiday> execute(Year year);
}
