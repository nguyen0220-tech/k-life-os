package kr.ac.catholic.klifeos.core.feature.working.service;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.feature.working.mapper.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.MonthlyWorkRecordSummaryResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.GetWorkRecordsByContractIdUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetWorkRecordsByContractIdService implements GetWorkRecordsByContractIdUseCase {
    protected static final int DATE_RANGE = 7;
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;

    @Override
    public MonthlyWorkRecordSummaryResult execute(Long contractId, YearMonth yearMonth, WorkingContract contract) {
        LocalDate rangeStartDate = yearMonth.atDay(1).minusDays(DATE_RANGE);
        LocalDate rangeEndDate = yearMonth.atEndOfMonth().plusDays(DATE_RANGE);

        List<WorkRecord> recordsByDateRange = workRecordPort.
                getWorkRecordsByContractIdAndDateRange(contractId, rangeStartDate, rangeEndDate);
        if (recordsByDateRange.isEmpty()) {
            return new MonthlyWorkRecordSummaryResult(List.of(), BigDecimal.ZERO, 0);
        }

        Set<LocalDate> dates = getHolidaySet(yearMonth);

        CalculateWageCommand command = WorkingDomainMapper.convertToCommand(contract);

        recordsByDateRange.forEach(r -> {
            r.setWorkTimeDetails();
            boolean isHoliday = dates.contains(r.getWorkingDay());
            r.setDailyWage(command, isHoliday);
        });

        List<WorkRecordResult> results = recordsByDateRange.stream()
                .map(WorkingDomainMapper::toWorkRecordResult)
                .toList();

        List<WorkRecord> thisMonthRecords = recordsByDateRange.stream()
                .filter(r -> YearMonth.from(r.getWorkingDay()).equals(yearMonth))
                .toList();

        BigDecimal juHyuSuDang = contract.getJuHyuSuDang(thisMonthRecords);

        BigDecimal grossSalary = contract.getGrossSalary(thisMonthRecords)
                .add(juHyuSuDang);
        long totalWorkTimeMinutes = calTotalWorkTimeMinutes(thisMonthRecords);

        return new MonthlyWorkRecordSummaryResult(results, grossSalary, totalWorkTimeMinutes);
    }

    private Set<LocalDate> getHolidaySet(YearMonth yearMonth) {
        LocalDate firstMonth = yearMonth.atDay(1);
        LocalDate lastMonth = yearMonth.atEndOfMonth();

        return holidayPort.getHolidaysFromDB(firstMonth, lastMonth).stream()
                .map(Holiday::getDate)
                .collect(Collectors.toSet());
    }

    private long calTotalWorkTimeMinutes(List<WorkRecord> records) {
        return records.stream()
                .mapToLong(r -> r.getTotalMinutes() + r.getOvertimeMinutes())
                .sum();
    }

}
