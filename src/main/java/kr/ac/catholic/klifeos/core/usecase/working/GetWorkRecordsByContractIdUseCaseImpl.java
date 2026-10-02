package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import kr.ac.catholic.klifeos.core.mapperdomain.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.result.MonthlyWorkRecordSummaryResult;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkRecordsByContractIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

import static kr.ac.catholic.klifeos.core.usecase.working.GetWorkingOverviewByUserIdUseCaseImpl.convertToCommand;

@UseCase
@RequiredArgsConstructor
public class GetWorkRecordsByContractIdUseCaseImpl implements GetWorkRecordsByContractIdUseCase {
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;

    @Override
    public MonthlyWorkRecordSummaryResult execute(Long contractId, YearMonth yearMonth, WorkingContract contract) {
        List<WorkRecord> records = workRecordPort.getThisMonthWorkRecords(contractId, yearMonth);
        if (records.isEmpty()) {
            return new MonthlyWorkRecordSummaryResult(List.of(), BigDecimal.ZERO, 0);
        }

        Set<LocalDate> dates = getHolidaySet(yearMonth);

        CalculateWageCommand command = convertToCommand(contract);

        records.forEach(r -> {
            r.setWorkTimeDetails();
            boolean isHoliday = dates.contains(r.getWorkingDay());
            r.setDailyWage(command, isHoliday);
        });

        List<WorkRecordResult> results = records.stream()
                .map(WorkingDomainMapper::toWorkRecordResult)
                .toList();

        BigDecimal juHyuSuDang = contract.getJuHyuSuDang(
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
