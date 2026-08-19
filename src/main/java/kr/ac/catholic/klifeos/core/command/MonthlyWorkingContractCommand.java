package kr.ac.catholic.klifeos.core.command;

import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class MonthlyWorkingContractCommand extends WorkingContractCommand {
    private PayType payType;
    private Boolean isEndOfMonthPay;
    private Integer payDayOfMonth;
    private BigDecimal weekendRate;
    private BigDecimal holidayRate;
    private BigDecimal nightShiftRate;
    private BigDecimal overtimeRate;
    private boolean eligibleForWeeklyHolidayAllowance;
}
