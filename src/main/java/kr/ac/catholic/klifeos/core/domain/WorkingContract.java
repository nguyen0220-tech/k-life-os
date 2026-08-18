package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.command.WorkingContractCommand;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.exception.UnsupportedStrategyException;
import lombok.*;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkingContract {
    private Long id;
    private User user;
    private String workingPlace;
    private String note;

    private PayType payType;         // 계산방법
    private PayCycle payCycle;       // 급여 유형
    private Boolean isEndOfMonthPay; // 월말 급여 여부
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

    private TaxPolicy taxPolicy;

    private LocalDateTime createdAt;

    public void createNewWorkingContract(WorkingContractCommand command) {
        this.workingPlace = command.getWorkingPlace();
        this.note = command.getNote();

        PayCycle payCycle = command.getPayCycle();
        switch (payCycle) {
            case DAILY -> setPayInfoOfDaily();
            case WEEKLY -> setPayInfoOfWeekly(command);
            case MONTHLY -> setPayInfoOfMonthly(command);
            default -> throw new UnsupportedStrategyException("지원하지 않는 급여 주기입니다");
        }

        this.baseWage = command.getBaseWage();
        this.weekendRate = command.getWeekendRate();
        this.holidayRate = command.getHolidayRate();
        this.nightShiftRate = command.getNightShiftRate();
        this.overtimeRate = command.getOvertimeRate();
        this.paidBreak = command.isPaidBreak();
        if (payCycle == PayCycle.DAILY) {
            this.eligibleForWeeklyHolidayAllowance = false;
        } else
            this.eligibleForWeeklyHolidayAllowance = command.isEligibleForWeeklyHolidayAllowance();
        this.createdAt = LocalDateTime.now();

        this.taxPolicy = getTaxPolicy(command);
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

    private void setManualEntryDetails(TaxPolicy taxPolicy, Double manualEntry, String description) {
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
        this.isEndOfMonthPay = null;
        this.payDayOfMonth = null;
        this.payDayOfWeek = null;
    }

    private void setPayInfoOfWeekly(WorkingContractCommand command) {
        this.payCycle = PayCycle.WEEKLY;
        this.payType = PayType.HOURLY;
        this.isEndOfMonthPay = null;
        this.payDayOfMonth = null;
        if (command.getPayDayOfWeek() == null) {
            throw new BadRequestException("주급 경우에는 급여 요일 입력 필수입니다");
        }
        this.payDayOfWeek = command.getPayDayOfWeek();
    }

    private void setPayInfoOfMonthly(WorkingContractCommand command) {
        this.payCycle = PayCycle.MONTHLY;
        this.payType = command.getPayType();
        this.isEndOfMonthPay = command.getIsEndOfMonthPay();
        setPayDayOfMonthByIsEndOfMonthPay(command.getIsEndOfMonthPay(), command.getPayDayOfMonth());
        this.payDayOfWeek = null;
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
}