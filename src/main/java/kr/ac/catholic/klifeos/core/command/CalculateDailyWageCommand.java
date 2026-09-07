package kr.ac.catholic.klifeos.core.command;

import kr.ac.catholic.klifeos.core.domain.constant.PayType;

import java.math.BigDecimal;

public record CalculateDailyWageCommand(
        PayType payType,
        BigDecimal baseWage,
        boolean isPaidBreak,
        BigDecimal weekendRate,
        BigDecimal holidayRate,
        BigDecimal nightShiftRate,
        BigDecimal overtimeRate
) {
}
