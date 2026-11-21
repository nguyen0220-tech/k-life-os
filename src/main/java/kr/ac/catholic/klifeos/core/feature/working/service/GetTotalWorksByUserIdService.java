package kr.ac.catholic.klifeos.core.feature.working.service;

import kr.ac.catholic.klifeos.core.exception.UnauthorizedException;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.feature.working.mapper.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingContractSummaryResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.GetTotalWorksByUserId;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetTotalWorksByUserIdService implements GetTotalWorksByUserId {
    private static final int DATE_RANGE = 7;
    private final WorkingContractPort workingContractPort;
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;

    @Override
    public List<WorkingContractSummaryResult> execute(Long userId, YearMonth yearMonth) {
        if (userId == null) {
            throw new UnauthorizedException("");
        }
        List<WorkingContract> contracts = workingContractPort.getAllByUserId(userId);

        if (contracts.isEmpty()) {
            return null;
        }

        List<Long> contractIds = contracts.stream()
                .map(WorkingContract::getId)
                .toList();

        Map<Long, List<WorkRecord>> recordsByContract = fetchAndGroupWorkRecords(contractIds, yearMonth);

        Set<LocalDate> holidays = getHolidaySet(yearMonth);

        return contracts.stream()
                .map(contract -> buildWorkingContractSummaryResult(
                        contract,
                        recordsByContract.getOrDefault(contract.getId(), List.of()),
                        holidays,
                        yearMonth
                ))
                .toList();
    }

    private Set<LocalDate> getHolidaySet(YearMonth yearMonth) {
        LocalDate firstMonth = yearMonth.atDay(1);
        LocalDate lastMonth = yearMonth.atEndOfMonth();

        return holidayPort.getHolidaysFromDB(firstMonth, lastMonth).stream()
                .map(Holiday::getDate)
                .collect(Collectors.toSet());
    }

    private Map<Long, List<WorkRecord>> fetchAndGroupWorkRecords(List<Long> contractIds, YearMonth yearMonth) {
        // Lấy thêm 7 ngày trước và sau của tháng truyền vào
        // để FE hiển thị làm mờ bảng lịch của 7 ngày tháng trước và sau
        LocalDate rangeStartDate = yearMonth.atDay(1).minusDays(DATE_RANGE);
        LocalDate rangeEndDate = yearMonth.atEndOfMonth().plusDays(DATE_RANGE);

        List<WorkRecord> records = workRecordPort.getWorkRecordsByContractIdsAndDateRange(
                contractIds,
                rangeStartDate,
                rangeEndDate
        );

        return records.stream()
                .collect(Collectors.groupingBy(r -> r.getContract().getId()));
    }

    private WorkingContractSummaryResult buildWorkingContractSummaryResult(
            WorkingContract contract,
            List<WorkRecord> recordsByContract,
            Set<LocalDate> holidays,
            YearMonth yearMonth) {
        CalculateWageCommand command = WorkingDomainMapper.convertToCommand(contract);

        recordsByContract.forEach(r -> {
            r.setWorkTimeDetails();
            boolean isHoliday = holidays.contains(r.getWorkingDay());
            r.setDailyWage(command, isHoliday);
        });

        List<WorkRecord> thisMonthRecords = recordsByContract.stream()
                .filter(r -> YearMonth.from(r.getWorkingDay()).equals(yearMonth))
                .toList();

        BigDecimal juHyuSuDang = contract.getJuHyuSuDang(thisMonthRecords);

        BigDecimal grossSalary = contract.getGrossSalary(thisMonthRecords)
                .add(juHyuSuDang);

        long totalWorkTimeMinutes = calTotalWorkTimeMinutes(thisMonthRecords);

        List<WorkRecordResult> recordResults = recordsByContract.stream()
                .map(WorkingDomainMapper::toWorkRecordResult)
                .toList();

        return new WorkingContractSummaryResult(
                contract.getId(),
                contract.getWorkingPlace(),
                grossSalary,
                totalWorkTimeMinutes,
                recordResults
        );
    }

    private long calTotalWorkTimeMinutes(List<WorkRecord> records) {
        return records.stream()
                .mapToLong(r -> r.getTotalMinutes() + r.getOvertimeMinutes())
                .sum();
    }
}
