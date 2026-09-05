package kr.ac.catholic.klifeos.core.usecase.working.strategy.salary;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;

import java.math.BigDecimal;

public class DailySalaryStrategy extends AbstractCalculateSalary {

    @Override
    public BigDecimal getBaseWage(PayType payType, BigDecimal basePay, int workingTimeMinutes, int workingDays) {
        return basePay.multiply(BigDecimal.valueOf(workingDays));
    }

    @Override
    public boolean isEligibleForWeeklyHolidayAllowance(boolean isApplicable) {
        return false;
    }

    @Override
    public PayCycle getPayCycle() {
        return PayCycle.DAILY;
    }
}
