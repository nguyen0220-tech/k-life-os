package kr.ac.catholic.klifeos.core.mapperdomain;

import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.result.HolidayResult;

public class HolidayDomainMapper {
    public static HolidayResult toHolidayResult(Holiday holiday) {
        return new HolidayResult(
                holiday.getDateName(),
                holiday.getDate()
        );
    }
}
