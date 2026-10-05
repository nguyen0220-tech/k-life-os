package kr.ac.catholic.klifeos.core.feature.working.port.in.result;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkingContractResult {
    private Long id;
    private Long userId;
    private String workingPlace;
    private String note;
    private PayType payType;
    private PayCycle payCycle;
    private boolean isEndOfMonthPay;
    private Integer payDayOfMonth;
    private DayOfWeek payDayOfWeek;
    private BigDecimal baseWage;
    private BigDecimal weekendRate;
    private BigDecimal holidayRate;
    private BigDecimal nightShiftRate;
    private BigDecimal overtimeRate;
    private boolean paidBreak;
    private boolean eligibleForWeeklyHolidayAllowance;
    private Set<DayOfWeek> contractualWorkingDays;
    private boolean nationalPension;
    private boolean healthInsurance;
    private boolean employmentInsurance;
    private boolean accidentInsurance;
    private boolean hasIncomeTax;
    private boolean hasLocalIncomeTax;
    private BigDecimal manualEntry;
    private String manualEntryDesc;
    private LocalDateTime createdAt;
}
