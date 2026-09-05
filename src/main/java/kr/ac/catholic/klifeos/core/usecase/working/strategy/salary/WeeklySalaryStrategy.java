package kr.ac.catholic.klifeos.core.usecase.working.strategy.salary;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;

import java.math.BigDecimal;

public class WeeklySalaryStrategy extends AbstractCalculateSalary {

    @Override
    public BigDecimal getBaseWage(PayType payType, BigDecimal basePay, int workingTimeMinutes, int workingDays) {
        return basePay.multiply(toHours(workingTimeMinutes));
    }

    @Override
    public boolean isEligibleForWeeklyHolidayAllowance(boolean isApplicable) {
        return isApplicable;
    }

    @Override
    public PayCycle getPayCycle() {
        return PayCycle.WEEKLY;
    }
}
