package kr.ac.catholic.klifeos.core.command;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;

@AllArgsConstructor
@Getter
@Setter
public class WorkingContractCommand {
    private String workingPlace;
    private String note;
    private BigDecimal baseWage;
    private PayType payType;
    private PayCycle payCycle;

    private Integer payDayOfMonth;
    private Boolean isEndOfMonthPay;
    private DayOfWeek payDayOfWeek;

    private BigDecimal weekendRate;
    private BigDecimal holidayRate;
    private BigDecimal nightShiftRate;
    private BigDecimal overtimeRate;

    private boolean paidBreak;
    private boolean eligibleForWeeklyHolidayAllowance;

    private boolean nationalPension;
    private boolean healthInsurance;
    private boolean employmentInsurance;
    private boolean accidentInsurance;

    private boolean hasIncomeTax;
    private boolean hasLocalIncomeTax;
    private Double manualEntry;
    private String manualEntryDesc;
}
