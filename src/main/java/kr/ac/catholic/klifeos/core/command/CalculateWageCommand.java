package kr.ac.catholic.klifeos.core.command;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.Set;

public record CalculateWageCommand(
        PayCycle payCycle,
        PayType payType,
        BigDecimal baseWage,
        boolean isPaidBreak,
        BigDecimal weekendRate,
        BigDecimal holidayRate,
        BigDecimal nightShiftRate,
        BigDecimal overtimeRate,
        TaxSummary taxSummary,
        boolean eligibleForWeeklyHolidayAllowance,
        Set<DayOfWeek> contractualWorkingDays
) {
}
