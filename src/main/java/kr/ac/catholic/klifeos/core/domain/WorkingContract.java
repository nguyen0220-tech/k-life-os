package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.command.DailyWorkingContractCommand;
import kr.ac.catholic.klifeos.core.command.MonthlyWorkingContractCommand;
import kr.ac.catholic.klifeos.core.command.WeeklyWorkingContractCommand;
import kr.ac.catholic.klifeos.core.command.WorkingContractCommand;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.exception.UnsupportedStrategyException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkingContract {
    private static final BigDecimal coefficientBasicPer = BigDecimal.valueOf(100);

    private Long id;
    private User user;
    private String workingPlace;
    private String note;

    private PayType payType;         // 계산방법
    private PayCycle payCycle;       // 급여 유형
    private boolean isEndOfMonthPay; // 월말 급여 여부
    private Integer payDayOfMonth;   // MONTHLY 급여일 1 -> 31
    private DayOfWeek payDayOfWeek;  // WEEKLY

    private BigDecimal baseWage;     // 기본급

    // 특근
    private BigDecimal weekendRate;
    private BigDecimal holidayRate;
    private BigDecimal nightShiftRate;
    private BigDecimal overtimeRate;

    private boolean paidBreak;       // 휴게신간 급여 계산 여부
    private boolean eligibleForWeeklyHolidayAllowance; // 주휴수당
    private Set<DayOfWeek> contractualWorkingDays; // 주휴수당 발생조건

    private TaxPolicy taxPolicy;

    private LocalDateTime createdAt;

    public void createNewWorkingContract(WorkingContractCommand command) {
        this.workingPlace = command.getWorkingPlace();
        this.note = command.getNote();
        this.baseWage = command.getBaseWage();
        this.payCycle = command.getPayCycle();
        this.taxPolicy = getTaxPolicy(command);
        this.createdAt = LocalDateTime.now();

        switch (command) {
            case DailyWorkingContractCommand ignored -> setPayInfoOfDaily();
            case WeeklyWorkingContractCommand weeklyWorkingContractCommand ->
                    setPayInfoOfWeekly(weeklyWorkingContractCommand);
            case MonthlyWorkingContractCommand monthlyWorkingContractCommand ->
                    setPayInfoOfMonthly(monthlyWorkingContractCommand);
            default -> throw new UnsupportedStrategyException("지원하지 않는 급여 주기입니다");
        }
    }

    private TaxPolicy getTaxPolicy(WorkingContractCommand command) {
        TaxPolicy taxPolicy = new TaxPolicy();
        taxPolicy.setNationalPension(command.isNationalPension());
        taxPolicy.setHealthInsurance(command.isHealthInsurance());
        taxPolicy.setEmploymentInsurance(command.isEmploymentInsurance());
        taxPolicy.setAccidentInsurance(command.isAccidentInsurance());
        taxPolicy.setHasIncomeTax(command.isHasIncomeTax());
        taxPolicy.setHasLocalIncomeTax(command.isHasLocalIncomeTax());
        setManualEntryDetails(taxPolicy, command.getManualEntry(), command.getManualEntryDesc());

        return taxPolicy;
    }

    private void setManualEntryDetails(TaxPolicy taxPolicy, BigDecimal manualEntry, String description) {
        if (manualEntry != null) {
            if (description == null) {
                throw new BadRequestException("세금 직접 입력 시 세금 내용을 기재해야 합니다");
            }
            taxPolicy.setManualEntry(manualEntry);
            taxPolicy.setManualEntryDesc(description);
        } else {
            taxPolicy.setManualEntry(null);
            taxPolicy.setManualEntryDesc(null);
        }

    }

    private void setPayInfoOfDaily() {
        this.payCycle = PayCycle.DAILY;
        this.payType = PayType.DAILY;
        this.paidBreak = true;
        this.isEndOfMonthPay = false;
        this.payDayOfMonth = null;
        this.payDayOfWeek = null;
        this.weekendRate = coefficientBasicPer;
        this.holidayRate = coefficientBasicPer;
        this.nightShiftRate = coefficientBasicPer;
        this.overtimeRate = coefficientBasicPer;
        this.eligibleForWeeklyHolidayAllowance = false;
    }

    private void setPayInfoOfWeekly(WeeklyWorkingContractCommand command) {
        this.paidBreak = command.isPaidBreak();
        this.payCycle = PayCycle.WEEKLY;
        this.payType = PayType.HOURLY;
        this.isEndOfMonthPay = false;
        this.payDayOfMonth = null;
        if (command.getPayDayOfWeek() == null) {
            throw new BadRequestException("주급 경우에는 급여 요일 입력 필수입니다");
        }
        this.payDayOfWeek = command.getPayDayOfWeek();
        setJuhyuSuDangContractual(
                command.isEligibleForWeeklyHolidayAllowance(),
                command.getContractualWorkingDays());
        setAdditionalPayRates(
                command.getWeekendRate(), command.getHolidayRate(),
                command.getNightShiftRate(), command.getOvertimeRate());
    }

    private void setPayInfoOfMonthly(MonthlyWorkingContractCommand command) {
        this.paidBreak = command.isPaidBreak();
        this.payCycle = PayCycle.MONTHLY;
        this.payType = command.getPayType();
        this.isEndOfMonthPay = command.isEndOfMonthPay();
        setPayDayOfMonthByIsEndOfMonthPay(command.isEndOfMonthPay(), command.getPayDayOfMonth());
        this.payDayOfWeek = null;
        setJuhyuSuDangContractual(
                command.isEligibleForWeeklyHolidayAllowance(),
                command.getContractualWorkingDays());
        setAdditionalPayRates(
                command.getWeekendRate(), command.getHolidayRate(),
                command.getNightShiftRate(), command.getOvertimeRate());
    }

    private void setJuhyuSuDangContractual(
            boolean eligibleForWeeklyHolidayAllowance,
            Set<DayOfWeek> contractualWorkingDays) {

        this.eligibleForWeeklyHolidayAllowance = eligibleForWeeklyHolidayAllowance;
        if (eligibleForWeeklyHolidayAllowance) {
            if (contractualWorkingDays == null) {
                throw new IllegalArgumentException("주휴수당 발생 시 근무일 조건을 입력해야 합니다");
            }
            this.contractualWorkingDays = contractualWorkingDays;
        }
    }

    private void setPayDayOfMonthByIsEndOfMonthPay(Boolean isEndOfMonthPay, Integer payDayOfMonth) {
        if (Boolean.TRUE.equals(isEndOfMonthPay)) {
            this.payDayOfMonth = null; // Cứ để null, lúc nào sinh bảng lương (Payslip) mới tính
        } else {
            if (payDayOfMonth == null || payDayOfMonth < 1 || payDayOfMonth > 31) {
                throw new BadRequestException("급여일이 올바르지 않습니다 (1~31)");
            }
            this.payDayOfMonth = payDayOfMonth;
        }
    }

    private void setAdditionalPayRates(BigDecimal weekendRate, BigDecimal holidayRate,
                                       BigDecimal nightShiftRate, BigDecimal overtimeRate) {
        this.weekendRate = weekendRate;
        this.holidayRate = holidayRate;
        this.nightShiftRate = nightShiftRate;
        this.overtimeRate = overtimeRate;
    }

    public boolean isSame(
            String workingPlace,
            String note) {
        return Objects.equals(this.workingPlace, workingPlace)
                && Objects.equals(this.note, note);
    }
}