package kr.ac.catholic.klifeos.core.command;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;

import java.math.BigDecimal;

public record CalculateSalaryCommand(
        //기본
        PayCycle payCycle,
        BigDecimal baseWage,
        boolean paidBreak,

        //근무 시간
        long workingTimeMinutes,
        int breakTimeMinutes,
        int overtimeMinutes,
        int nighttimeMinutes,

        //수당
        boolean eligibleForWeeklyHolidayAllowance,
        BigDecimal weekendRate,
        BigDecimal holidayRate,
        BigDecimal nightShiftRate,
        BigDecimal overtimeRate,

        //세금
        boolean nationalPension,
        boolean healthInsurance,
        boolean employmentInsurance,
        boolean accidentInsurance,
        boolean hasIncomeTax,
        boolean hasLocalIncomeTax,
        BigDecimal manualEntry
) {
}
