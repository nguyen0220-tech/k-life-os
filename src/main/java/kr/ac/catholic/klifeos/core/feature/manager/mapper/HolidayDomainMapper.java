package kr.ac.catholic.klifeos.core.feature.manager.mapper;

import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.HolidayResult;

public class HolidayDomainMapper {
    public static HolidayResult toHolidayResult(Holiday holiday) {
        return new HolidayResult(
                holiday.getDateName(),
                holiday.getDate()
        );
    }
}
