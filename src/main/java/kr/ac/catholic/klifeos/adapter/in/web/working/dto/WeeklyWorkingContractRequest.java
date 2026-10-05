package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.Set;

@Getter
@Setter
public class WeeklyWorkingContractRequest extends WorkingContractRequest {
    @NotNull(message = "필수 항목")
    private DayOfWeek payDayOfWeek;

    @NotNull(message = "필수 항목")
    private boolean paidBreak;

    @NotNull(message = "필수 항목")
    private boolean eligibleForWeeklyHolidayAllowance;

    private Set<DayOfWeek> contractualWorkingDays;

    @NotNull(message = "필수 항목")
    @DecimalMin(value = "100", message = "100% 이상이어야 합니다")
    private BigDecimal weekendRate;

    @NotNull(message = "필수 항목")
    @DecimalMin(value = "100", message = "100% 이상이어야 합니다")
    private BigDecimal holidayRate;

    @NotNull(message = "필수 항목")
    @DecimalMin(value = "100", message = "100% 이상이어야 합니다")
    private BigDecimal nightShiftRate;

    @NotNull(message = "필수 항목")
    @DecimalMin(value = "100", message = "100% 이상이어야 합니다")
    private BigDecimal overtimeRate;
}
