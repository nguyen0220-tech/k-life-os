package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.Set;

@Getter
@Setter
public class MonthlyWorkingContractRequest extends WorkingContractRequest {
    @NotNull(message = "필수 항목")
    private boolean paidBreak;

    @NotNull(message = "필수 항목")
    private PayType payType;

    @JsonProperty("isEndOfMonthPay")
    @NotNull(message = "필수 항목")
    private boolean isEndOfMonthPay;

    private Integer payDayOfMonth;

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

    @NotNull(message = "필수 항목")
    private boolean eligibleForWeeklyHolidayAllowance;

    private Set<DayOfWeek> contractualWorkingDays;
}
