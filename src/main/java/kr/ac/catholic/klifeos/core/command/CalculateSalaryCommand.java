package kr.ac.catholic.klifeos.core.command;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/*
    하루 급여 계산
 */

@Getter
@Setter
public class CalculateSalaryCommand {
    //기본
    private PayType payType;
    private PayCycle payCycle;
    private BigDecimal baseWage;
    private boolean paidBreak;

    //근무 시간
    private int workingTimeMinutes;
    private int breakTimeMinutes;
    private int overtimeMinutes;
    private int nighttimeMinutes;

    //수당
//    private boolean eligibleForWeeklyHolidayAllowance;
    private BigDecimal weekendRate;
    private BigDecimal holidayRate;
    private BigDecimal nightShiftRate;
    private BigDecimal overtimeRate;

    //세금
    private boolean nationalPension;
    private boolean healthInsurance;
    private boolean employmentInsurance;
    private boolean accidentInsurance;
    private boolean hasIncomeTax;
    private boolean hasLocalIncomeTax;
    private BigDecimal manualEntr;


//    //기본
//    private PayType payType;
//    private BigDecimal baseWage;
//    private boolean paidBreak;
//
//    //근무 시간
//    private long workingTimeMinutes;
//    private int breakTimeMinutes;
//    private int overtimeMinutes;
//    private int nighttimeMinutes;
//
//    //수당
//    private boolean eligibleForWeeklyHolidayAllowance;
//    private BigDecimal weekendRate;
//    private BigDecimal holidayRate;
//    private BigDecimal nightShiftRate;
//    private BigDecimal overtimeRate;
//
//    //세금
//    private boolean nationalPension;
//    private boolean healthInsurance;
//    private boolean employmentInsurance;
//    private boolean accidentInsurance;
//    private boolean hasIncomeTax;
//    private boolean hasLocalIncomeTax;
//    private BigDecimal manualEntr;

}
