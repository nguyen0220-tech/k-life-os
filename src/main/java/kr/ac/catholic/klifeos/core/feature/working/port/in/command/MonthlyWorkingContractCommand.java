package kr.ac.catholic.klifeos.core.feature.working.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.Set;

@Getter
@Setter
public class MonthlyWorkingContractCommand extends WorkingContractCommand {
    private boolean paidBreak;
    private PayType payType;
    private boolean isEndOfMonthPay;
    private Integer payDayOfMonth;
    private BigDecimal weekendRate;
    private BigDecimal holidayRate;
    private BigDecimal nightShiftRate;
    private BigDecimal overtimeRate;
    private boolean eligibleForWeeklyHolidayAllowance;
    private Set<DayOfWeek> contractualWorkingDays;
}
