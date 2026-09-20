package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.command.TaxSummary;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.mapperdomain.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.result.TaxRates;
import kr.ac.catholic.klifeos.core.result.WorkingContractOverviewResult;
import kr.ac.catholic.klifeos.core.result.WorkingOverviewResult;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingOverviewByUserIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.TaxRatePort;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static kr.ac.catholic.klifeos.core.usecase.working.GetWorkRecordsByContractIdUseCaseImpl.getGrossSalary;
import static kr.ac.catholic.klifeos.core.usecase.working.GetWorkRecordsByContractIdUseCaseImpl.getJuHyuSuDang;

@UseCase
@RequiredArgsConstructor
public class GetWorkingOverviewByUserIdUseCaseImpl implements GetWorkingOverviewByUserIdUseCase {
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);

    private final WorkingContractPort workingContractPort;
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;
    private final TaxRatePort taxRatePort;

    @Override
    public WorkingOverviewResult execute(Long userId, YearMonth yearMonth) {
        // 1. Lấy danh sách hợp đồng
        List<WorkingContract> workingContracts = workingContractPort.getAllByUserId(userId);
        if (workingContracts.isEmpty()) {
            return new WorkingOverviewResult(List.of(), 0, yearMonth);
        }

        // 2.Batch
        Map<Long, List<WorkRecord>> recordsByContract = fetchAndGroupWorkRecords(workingContracts, yearMonth);
        Set<LocalDate> holidays = getHolidaySet(yearMonth);

        // Tax
        TaxRates taxRates = taxRatePort.getTaxRates();

        // 3. Tính toán và Map kết quả
        List<WorkingContractOverviewResult> workingContractResults = workingContracts.stream()
                .map(contract -> {
                    List<WorkRecord> workRecords = recordsByContract.getOrDefault(contract.getId(), List.of());
                    return buildContractOverviewResult(contract, workRecords, holidays, taxRates);
                })
                .toList();

        return new WorkingOverviewResult(workingContractResults, workingContracts.size(), yearMonth);
    }

    private Map<Long, List<WorkRecord>> fetchAndGroupWorkRecords(List<WorkingContract> contracts, YearMonth yearMonth) {
        List<Long> contractIds = contracts.stream()
                .map(WorkingContract::getId)
                .toList();

        List<WorkRecord> records = workRecordPort.getThisMonthWorkRecordsByContractIds(contractIds, yearMonth);

        return records.stream()
                .collect(Collectors.groupingBy(r -> r.getContract().getId()));
    }

    private WorkingContractOverviewResult buildContractOverviewResult(
            WorkingContract contract,
            List<WorkRecord> workRecords,
            Set<LocalDate> holidays,
            TaxRates taxRates) {

        CalculateWageCommand command = convertToCommand(contract);

        // 1. Cập nhật chi tiết thời gian và lương cho từng Record
        workRecords.forEach(r -> {
            r.setWorkTimeDetails();
            boolean isHoliday = holidays.contains(r.getWorkingDay());
            r.setDailyWage(command, isHoliday);
        });

        // 2. Map Entity -> Result
        WorkingContractOverviewResult result = WorkingDomainMapper.workingContractOverviewResult(contract);

        // 3. Tính toán Lương và Thuế
        BigDecimal juHyuSuDang = getJuHyuSuDang(
                contract.getPayCycle(),
                command.payType(),
                contract.isEligibleForWeeklyHolidayAllowance(),
                contract.isPaidBreak(),
                contract.getContractualWorkingDays(),
                contract.getBaseWage(),
                workRecords.stream()
                        .map(WorkingDomainMapper::toWorkRecordResult)
                        .toList()
        );

        BigDecimal grossSalary = getGrossSalary(workRecords, contract.getPayType(), contract.getBaseWage())
                .add(juHyuSuDang);

        BigDecimal totalTax = calculateTotalTax(grossSalary, command.taxSummary(), taxRates);
        BigDecimal netSalary = grossSalary.subtract(totalTax);

        result.setNetSalary(netSalary);
        result.setThisMonthWorkLastDate(getLastWorkingDay(workRecords));

        return result;
    }

    private CalculateWageCommand convertToCommand(WorkingContract contract) {
        return new CalculateWageCommand(
                contract.getPayCycle(),
                contract.getPayType(),
                contract.getBaseWage(),
                contract.isPaidBreak(),
                contract.getWeekendRate(),
                contract.getHolidayRate(),
                contract.getNightShiftRate(),
                contract.getOvertimeRate(),
                new TaxSummary(
                        contract.getTaxPolicy().isNationalPension(),
                        contract.getTaxPolicy().isHealthInsurance(),
                        contract.getTaxPolicy().isEmploymentInsurance(),
                        contract.getTaxPolicy().isHasIncomeTax(),
                        contract.getTaxPolicy().isHasLocalIncomeTax(),
                        contract.getTaxPolicy().getManualEntry()
                ),
                contract.isEligibleForWeeklyHolidayAllowance(),
                contract.getContractualWorkingDays()
        );
    }

    private Set<LocalDate> getHolidaySet(YearMonth yearMonth) {
        LocalDate firstMonth = yearMonth.atDay(1);
        LocalDate lastMonth = yearMonth.atEndOfMonth();

        return holidayPort.getHolidaysFromDB(firstMonth, lastMonth).stream()
                .map(Holiday::getDate)
                .collect(Collectors.toSet());
    }

    private LocalDate getLastWorkingDay(List<WorkRecord> workRecords) {
        return workRecords.stream()
                .map(WorkRecord::getWorkingDay)
                .filter(workingDay -> workingDay.isBefore(LocalDate.now()))
                .distinct()
                .max(LocalDate::compareTo)
                .orElse(null);
    }

    private BigDecimal calculateTotalTax(BigDecimal grossSalary, TaxSummary taxSummary, TaxRates rates) {
        BigDecimal pension = BigDecimal.ZERO;
        BigDecimal health = BigDecimal.ZERO;
        BigDecimal longTermCare = BigDecimal.ZERO;
        BigDecimal employment = BigDecimal.ZERO;
        BigDecimal incomeTax = BigDecimal.ZERO;
        BigDecimal localTax = BigDecimal.ZERO;
        BigDecimal manualEntry = BigDecimal.ZERO;

        if (taxSummary.nationalPension()) {
            pension = grossSalary.multiply(rates.nationalPension())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (taxSummary.healthInsurance()) {
            health = grossSalary.multiply(rates.healthInsurance())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
            longTermCare = health.multiply(rates.longTermCare())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (taxSummary.employmentInsurance()) {
            employment = grossSalary.multiply(rates.employmentInsurance())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (taxSummary.hasIncomeTax()) {
            incomeTax = grossSalary.multiply(rates.mockIncomeTax())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (taxSummary.hasLocalIncomeTax()) {
            localTax = incomeTax.multiply(rates.localIncomeTax())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (taxSummary.manualEntry() != null) {
            manualEntry = grossSalary.multiply(taxSummary.manualEntry())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        return pension.add(health).add(employment).add(incomeTax).add(longTermCare).add(localTax).add(manualEntry);
    }
}