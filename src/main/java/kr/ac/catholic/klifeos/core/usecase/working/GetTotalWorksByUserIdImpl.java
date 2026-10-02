package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.mapperdomain.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractSummaryResult;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetTotalWorksByUserId;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static kr.ac.catholic.klifeos.core.usecase.working.GetWorkRecordsByContractIdUseCaseImpl.getGrossSalary;
import static kr.ac.catholic.klifeos.core.usecase.working.GetWorkingOverviewByUserIdUseCaseImpl.convertToCommand;

@UseCase
@RequiredArgsConstructor
public class GetTotalWorksByUserIdImpl implements GetTotalWorksByUserId {
    private final WorkingContractPort workingContractPort;
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;

    @Override
    public List<WorkingContractSummaryResult> execute(Long userId, YearMonth yearMonth) {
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
                        holidays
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

        List<WorkRecord> records = workRecordPort.getThisMonthWorkRecordsByContractIds(contractIds, yearMonth);

        return records.stream()
                .collect(Collectors.groupingBy(r -> r.getContract().getId()));
    }

    private WorkingContractSummaryResult buildWorkingContractSummaryResult(
            WorkingContract contract,
            List<WorkRecord> recordsByContract,
            Set<LocalDate> holidays) {

        CalculateWageCommand command = convertToCommand(contract);

        recordsByContract.forEach(r -> {
            r.setWorkTimeDetails();
            boolean isHoliday = holidays.contains(r.getWorkingDay());
            r.setDailyWage(command, isHoliday);
        });

        List<WorkRecordResult> recordResults = recordsByContract.stream()
                .map(WorkingDomainMapper::toWorkRecordResult)
                .toList();

        BigDecimal juHyuSuDang = contract.getJuHyuSuDang(
                contract.getPayCycle(),
                command.payType(),
                contract.isEligibleForWeeklyHolidayAllowance(),
                contract.isPaidBreak(),
                contract.getContractualWorkingDays(),
                contract.getBaseWage(),
                recordResults
        );
        BigDecimal grossSalary = getGrossSalary(
                recordsByContract,
                contract.getPayType(),
                contract.getBaseWage())
                .add(juHyuSuDang);

        return new WorkingContractSummaryResult(
                contract.getId(),
                contract.getWorkingPlace(),
                grossSalary,
                0,
                recordResults
        );
    }
}
