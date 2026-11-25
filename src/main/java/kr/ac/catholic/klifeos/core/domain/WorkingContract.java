package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.*;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.exception.UnsupportedStrategyException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkingContract {
    private static final BigDecimal coefficientBasicPer = BigDecimal.valueOf(100);
    private static final long WORK_TIME_CONDITION = 900; // 15*60
    private static final long STANDARD_WEEKLY_MINUTES = 2400; // 40*60
    private static final long STANDARD_DAILY_WORK_MINUTES = 480; // 8*60
    private static final long MINUTES_PER_HOUR = 60;
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);

    private Long id;
    private User user;
    private String workingPlace;
    private String note;

    private PayType payType;         // 계산방법
    private PayCycle payCycle;       // 급여 유형
    private boolean endOfMonthPay; // 월말 급여 여부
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
        this.endOfMonthPay = false;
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
        this.endOfMonthPay = false;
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
        this.endOfMonthPay = command.isEndOfMonthPay();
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

    public BigDecimal getJuHyuSuDang(List<WorkRecord> results) {

        BigDecimal juHyuSuDang = BigDecimal.ZERO;
        if (this.payCycle == PayCycle.DAILY ||
                this.payType == PayType.DAILY || this.payType == PayType.MONTHLY ||
                !this.eligibleForWeeklyHolidayAllowance) {
            return juHyuSuDang;
        }

        List<List<WorkRecord>> recordsIntoWeeks = splitRecordsIntoWeeks(results);
        for (List<WorkRecord> recordByWeekly : recordsIntoWeeks) {
            BigDecimal weeklySuDang = calculateJuHyuSuDangWeekly(
                    this.contractualWorkingDays,
                    this.paidBreak,
                    this.baseWage,
                    recordByWeekly);

            juHyuSuDang = juHyuSuDang.add(weeklySuDang);
        }
        return juHyuSuDang;
    }

    private List<List<WorkRecord>> splitRecordsIntoWeeks(List<WorkRecord> records) {
        Map<LocalDate, List<WorkRecord>> groupedByMonday = records.stream()
                .collect(Collectors.groupingBy(
                        record -> record.getWorkingDay().with(DayOfWeek.MONDAY), // Key: Lấy workingDay của object ép về Thứ 2
                        TreeMap::new, // Dùng TreeMap để danh sách các tuần tự động sắp xếp theo thời gian
                        Collectors.toList()));

        // Trả về danh sách các tuần (List của List)
        return new ArrayList<>(groupedByMonday.values());
    }

    private BigDecimal calculateJuHyuSuDangWeekly(
            Set<DayOfWeek> contractualWorkingDays,
            boolean isPaidBreak, BigDecimal baseWage,
            List<WorkRecord> recordResults) {

        long weeklyWorkTimeMinutes = getJuHyuTimeMinutes(isPaidBreak, recordResults);

        Set<DayOfWeek> actualWorkingDays = recordResults.stream()
                .map(WorkRecord::getWorkingDay)
                .map(LocalDate::getDayOfWeek).collect(Collectors.toSet());

        if (!isJuHyuSuDangEligible(weeklyWorkTimeMinutes, contractualWorkingDays, actualWorkingDays)) {
            return BigDecimal.ZERO;
        }

        if (weeklyWorkTimeMinutes > STANDARD_WEEKLY_MINUTES) {
            weeklyWorkTimeMinutes = STANDARD_WEEKLY_MINUTES;
        }

        // (근무시간 / 40) * 8 * 최저시급
        return BigDecimal.valueOf(weeklyWorkTimeMinutes)
                .multiply(BigDecimal.valueOf(STANDARD_DAILY_WORK_MINUTES).multiply(baseWage))
                .divide(BigDecimal.valueOf(STANDARD_WEEKLY_MINUTES * MINUTES_PER_HOUR), 2, RoundingMode.HALF_UP);
    }

    private long getJuHyuTimeMinutes(boolean isPaidBreak, List<WorkRecord> records) {
        return records.stream().mapToLong(r -> {
            long minutes = r.getTotalMinutes();
            if (!isPaidBreak) {
                minutes -= (r.getBreakNormalMinutes() + r.getBreakNightMinutes());
            }

            return Math.min(minutes, STANDARD_DAILY_WORK_MINUTES);
        }).sum();
    }

    private boolean isJuHyuSuDangEligible(
            long workTimeMinutes,
            Set<DayOfWeek> contractualWorkingDays,
            Set<DayOfWeek> actualWorkingDays) {

        boolean workTimeCondition = workTimeMinutes >= WORK_TIME_CONDITION;
        boolean workDayCondition = actualWorkingDays.containsAll(contractualWorkingDays);

        return workTimeCondition && workDayCondition;
    }

    public BigDecimal getGrossSalary(List<WorkRecord> records) {
        if (records.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return switch (this.payType) {
            case MONTHLY -> this.baseWage;
            case DAILY -> this.baseWage.multiply(BigDecimal.valueOf(records.size()));
            case HOURLY -> records.stream()
                    .map(WorkRecord::getWage)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            case null -> throw new IllegalArgumentException("지원하지 않는 급여 유형입니다");
        };
    }

    public YearMonth getTargetWorkMonth(LocalDate currentDate) {
        //Nếu là lương ngày/tuần thì trả về tháng này
        if (this.payCycle == PayCycle.DAILY || this.payCycle == PayCycle.WEEKLY) {
            return YearMonth.from(currentDate);
        }

        int payDay = this.endOfMonthPay ? currentDate.lengthOfMonth() : this.payDayOfMonth;

        // Nếu hôm nay ĐÃ QUA ngày nhận lương của tháng này -> Chu kỳ tiếp theo sẽ trả cho tháng HIỆN TẠI
        if (currentDate.getDayOfMonth() > payDay) {
            return YearMonth.from(currentDate);
        }
        // Nếu hôm nay CHƯA TỚI hoặc ĐÚNG BẰNG ngày nhận lương -> Sắp tới sẽ nhận lương của tháng TRƯỚC
        else {
            return YearMonth.from(currentDate).minusMonths(1);
        }
    }


    public BigDecimal calculateTotalTax(
            BigDecimal grossSalary,
            BigDecimal nationalPensionRate,
            BigDecimal healthInsuranceRate, BigDecimal longTermCareRate,
            BigDecimal employmentInsuranceRate,
            BigDecimal mockIncomeTaxRate, BigDecimal localIncomeTaxRate) {

        BigDecimal pension = BigDecimal.ZERO;
        BigDecimal health = BigDecimal.ZERO;
        BigDecimal longTermCare = BigDecimal.ZERO;
        BigDecimal employment = BigDecimal.ZERO;
        BigDecimal incomeTax = BigDecimal.ZERO;
        BigDecimal localTax = BigDecimal.ZERO;
        BigDecimal manualEntry = BigDecimal.ZERO;

        if (this.taxPolicy.isNationalPension()) {
            pension = grossSalary.multiply(nationalPensionRate)
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (this.taxPolicy.isHealthInsurance()) {
            health = grossSalary.multiply(healthInsuranceRate)
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
            longTermCare = health.multiply(longTermCareRate)
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (this.taxPolicy.isEmploymentInsurance()) {
            employment = grossSalary.multiply(employmentInsuranceRate)
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (this.taxPolicy.isHasIncomeTax()) {
            incomeTax = grossSalary.multiply(mockIncomeTaxRate)
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (this.taxPolicy.isHasLocalIncomeTax()) {
            localTax = incomeTax.multiply(localIncomeTaxRate)
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (this.taxPolicy.getManualEntry() != null) {
            manualEntry = grossSalary.multiply(this.taxPolicy.getManualEntry())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        return pension.add(health).add(employment).add(incomeTax).add(longTermCare).add(localTax).add(manualEntry);
    }
}