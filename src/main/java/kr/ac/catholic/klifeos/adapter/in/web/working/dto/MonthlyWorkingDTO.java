package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.Set;

@AllArgsConstructor
@Getter
@Setter
public class MonthlyWorkingDTO implements WorkingTargetDTO {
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
