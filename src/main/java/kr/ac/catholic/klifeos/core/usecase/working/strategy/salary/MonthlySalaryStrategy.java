package kr.ac.catholic.klifeos.core.usecase.working.strategy.salary;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;

import java.math.BigDecimal;

public class MonthlySalaryStrategy extends AbstractCalculateSalary {
    @Override
    public BigDecimal getBaseWage(PayType payType, BigDecimal basePay, int workingTimeMinutes, int workingDays) {
        return switch (payType) {
            case HOURLY -> basePay.multiply(toHours(workingTimeMinutes));
            case DAILY -> basePay.multiply(BigDecimal.valueOf(workingDays));
            case MONTHLY -> basePay;
        };
    }

    @Override
    public boolean isEligibleForWeeklyHolidayAllowance(boolean isApplicable) {
        return isApplicable;
    }

    @Override
    public PayCycle getPayCycle() {
        return PayCycle.MONTHLY;
    }
}
