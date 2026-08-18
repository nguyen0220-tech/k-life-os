package kr.ac.catholic.klifeos.adapter.in.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;

@Getter
@Setter
public class WorkingContractRequest {
    @NotBlank(message = "필수 항목")
    private String workingPlace;

    private String note;

    @NotNull(message = "필수 항목")
    private BigDecimal baseWage;

    @NotNull(message = "필수 항목")
    private PayType payType;

    @NotNull(message = "필수 항목")
    private PayCycle payCycle;

    private Integer payDayOfMonth;
    private Boolean isEndOfMonthPay;
    private DayOfWeek payDayOfWeek;

    @NotNull(message = "필수 항목")
    @DecimalMin(value = "100", message = "100% 이상 입력해야 합니다")
    private BigDecimal weekendRate;

    @NotNull(message = "필수 항목")
    @DecimalMin(value = "100", message = "100% 이상 입력해야 합니다")
    private BigDecimal holidayRate;

    @NotNull(message = "필수 항목")
    @DecimalMin(value = "100", message = "100% 이상 입력해야 합니다")
    private BigDecimal nightShiftRate;

    @NotNull(message = "필수 항목")
    @DecimalMin(value = "100", message = "100% 이상 입력해야 합니다")
    private BigDecimal overtimeRate;

    @NotNull(message = "필수 항목")
    private boolean paidBreak;

    @NotNull(message = "필수 항목")
    private boolean eligibleForWeeklyHolidayAllowance;

    @NotNull(message = "필수 항목")
    private boolean nationalPension;

    @NotNull(message = "필수 항목")
    private boolean healthInsurance;

    @NotNull(message = "필수 항목")
    private boolean employmentInsurance;

    @NotNull(message = "필수 항목")
    private boolean accidentInsurance;

    private boolean hasIncomeTax;

    @NotNull(message = "필수 항목")
    private boolean hasLocalIncomeTax;

    private Double manualEntry;
    private String manualEntryDesc;
}
