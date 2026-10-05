package kr.ac.catholic.klifeos.core.feature.working.port.in.command;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.Set;

@Getter
@Setter
public class WeeklyWorkingContractCommand extends WorkingContractCommand {
    private boolean paidBreak;
    private DayOfWeek payDayOfWeek;
    private boolean eligibleForWeeklyHolidayAllowance;
    private Set<DayOfWeek> contractualWorkingDays;
    private BigDecimal weekendRate;
    private BigDecimal holidayRate;
    private BigDecimal nightShiftRate;
    private BigDecimal overtimeRate;
}
