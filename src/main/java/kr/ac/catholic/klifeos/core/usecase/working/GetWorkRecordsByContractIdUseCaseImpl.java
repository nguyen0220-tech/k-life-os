package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import kr.ac.catholic.klifeos.core.mapperdomain.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.result.MonthlyWorkRecordSummaryResult;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkRecordsByContractIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetWorkRecordsByContractIdUseCaseImpl implements GetWorkRecordsByContractIdUseCase {
    private static final long WORK_TIME_CONDITION = 900; // 15*60
    private static final long STANDARD_WEEKLY_MINUTES = 2400; // 40*60
    private static final long STANDARD_DAILY_WORK_MINUTES = 480; // 8*60
    private static final long MINUTES_PER_HOUR = 60;

    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;

    @Override
    public MonthlyWorkRecordSummaryResult execute(Long contractId, YearMonth yearMonth, CalculateWageCommand command) {
        List<WorkRecord> records = workRecordPort.getThisMonthWorkRecords(contractId, yearMonth);
        if (records.isEmpty()) {
            return new MonthlyWorkRecordSummaryResult(List.of(), BigDecimal.ZERO, 0);
        }

        Set<LocalDate> dates = getHolidaySet(yearMonth);

        records.forEach(r -> {
            r.setWorkTimeDetails();
            boolean isHoliday = dates.contains(r.getWorkingDay());
            r.setDailyWage(command, isHoliday);
        });

        List<WorkRecordResult> results = records.stream()
                .map(WorkingDomainMapper::toWorkRecordResult)
                .toList();

        BigDecimal juHyuSuDang = getJuHyuSuDang(
                command.payCycle(),
                command.payType(),
                command.eligibleForWeeklyHolidayAllowance(),
                command.isPaidBreak(),
                command.contractualWorkingDays(),
                command.baseWage(),
                results
        );

        BigDecimal grossSalary = calculateGrossSalary(records, command.payType(), command.baseWage())
                .add(juHyuSuDang);
        long totalWorkTimeMinutes = calTotalWorkTimeMinutes(records);

        return new MonthlyWorkRecordSummaryResult(results, grossSalary, totalWorkTimeMinutes);
    }

    protected static BigDecimal getJuHyuSuDang(
            PayCycle payCycle,
            PayType payType,
            boolean eligibleForWeeklyHolidayAllowance,
            boolean paidBreak,
            Set<DayOfWeek> contractualWorkingDays,
            BigDecimal baseWage,
            List<WorkRecordResult> results) {

        BigDecimal juHyuSuDang = BigDecimal.ZERO;
        if (payCycle == PayCycle.DAILY ||
                payType == PayType.DAILY || payType == PayType.MONTHLY ||
                !eligibleForWeeklyHolidayAllowance) {
            return juHyuSuDang;
        }

        List<List<WorkRecordResult>> recordsIntoWeeks = splitRecordsIntoWeeks(results);
        for (List<WorkRecordResult> recordByWeekly : recordsIntoWeeks) {
            BigDecimal weeklySuDang = calculateJuHyuSuDangWeekly(
                    contractualWorkingDays,
                    paidBreak,
                    baseWage,
                    recordByWeekly);

            juHyuSuDang = juHyuSuDang.add(weeklySuDang);
        }
        return juHyuSuDang;
    }

    private static List<List<WorkRecordResult>> splitRecordsIntoWeeks(List<WorkRecordResult> results) {
        Map<LocalDate, List<WorkRecordResult>> groupedByMonday = results.stream()
                .collect(Collectors.groupingBy(
                        record -> record.getWorkingDay().with(DayOfWeek.MONDAY), // Key: Lấy workingDay của object ép về Thứ 2
                        TreeMap::new, // Dùng TreeMap để danh sách các tuần tự động sắp xếp theo thời gian
                        Collectors.toList()));

        // Trả về danh sách các tuần (List của List)
        return new ArrayList<>(groupedByMonday.values());
    }

    private static BigDecimal calculateJuHyuSuDangWeekly(
            Set<DayOfWeek> contractualWorkingDays,
            boolean isPaidBreak, BigDecimal baseWage,
            List<WorkRecordResult> recordResults) {

        long weeklyWorkTimeMinutes = getJuHyuTimeMinutes(isPaidBreak, recordResults);

        Set<DayOfWeek> actualWorkingDays = recordResults.stream()
                .map(WorkRecordResult::getWorkingDay)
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

    private static long getJuHyuTimeMinutes(boolean isPaidBreak, List<WorkRecordResult> recordResults) {
        return recordResults.stream().mapToLong(r -> {
            long minutes = r.getTotalMinutes();
            if (!isPaidBreak) {
                minutes -= (r.getBreakNormalMinutes() + r.getBreakNightMinutes());
            }

            return Math.min(minutes, STANDARD_DAILY_WORK_MINUTES);
        }).sum();
    }

    private static boolean isJuHyuSuDangEligible(
            long workTimeMinutes,
            Set<DayOfWeek> contractualWorkingDays,
            Set<DayOfWeek> actualWorkingDays) {

        boolean workTimeCondition = workTimeMinutes >= WORK_TIME_CONDITION;
        boolean workDayCondition = actualWorkingDays.containsAll(contractualWorkingDays);

        return workTimeCondition && workDayCondition;
    }

    private Set<LocalDate> getHolidaySet(YearMonth yearMonth) {
        LocalDate firstMonth = yearMonth.atDay(1);
        LocalDate lastMonth = yearMonth.atEndOfMonth();

        return holidayPort.getHolidaysFromDB(firstMonth, lastMonth).stream()
                .map(Holiday::getDate)
                .collect(Collectors.toSet());
    }

    private BigDecimal calculateGrossSalary(List<WorkRecord> records, PayType payType, BigDecimal baseWage) {

        return getGrossSalary(records, payType, baseWage);
    }

    protected static BigDecimal getGrossSalary(List<WorkRecord> records, PayType payType, BigDecimal baseWage) {
        return switch (payType) {
            case MONTHLY -> baseWage;
            case DAILY -> baseWage.multiply(BigDecimal.valueOf(records.size()));
            case HOURLY -> records.stream()
                    .map(WorkRecord::getWage)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            case null -> throw new IllegalArgumentException("지원하지 않는 급여 유형입니다");
        };
    }

    private long calTotalWorkTimeMinutes(List<WorkRecord> records) {
        return records.stream().mapToLong(r -> r.getTotalMinutes() + r.getOvertimeMinutes()).sum();
    }

}
