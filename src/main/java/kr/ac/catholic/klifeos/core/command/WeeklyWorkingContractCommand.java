package kr.ac.catholic.klifeos.core.command;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;

@Getter
@Setter
public class WeeklyWorkingContractCommand extends WorkingContractCommand {
    private boolean paidBreak;
    private DayOfWeek payDayOfWeek;
    private boolean eligibleForWeeklyHolidayAllowance;
    private BigDecimal weekendRate;
    private BigDecimal holidayRate;
    private BigDecimal nightShiftRate;
    private BigDecimal overtimeRate;
}
