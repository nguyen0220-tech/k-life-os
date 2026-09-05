package kr.ac.catholic.klifeos.core.usecase.working.strategy.salary;

import kr.ac.catholic.klifeos.core.command.CalculateSalaryCommand;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;


import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class AbstractCalculateSalary implements CalculateSalaryHandler {

    @Override
    public BigDecimal calculator(CalculateSalaryCommand command) {
        int workingHours = command.isPaidBreak() ?
                (command.getWorkingTimeMinutes() - command.getBreakTimeMinutes()) : command.getWorkingTimeMinutes();


        BigDecimal additionalSalary = BigDecimal.ZERO;

        return null;
    }

    protected BigDecimal toHours(int workingTimeMinutes) {
        return BigDecimal.valueOf(workingTimeMinutes)
                .divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
    }

    public abstract BigDecimal getBaseWage(PayType payType, BigDecimal basePay, int workingTimeMinutes, int workingDays);

    public abstract boolean isEligibleForWeeklyHolidayAllowance(boolean isApplicable);
}
