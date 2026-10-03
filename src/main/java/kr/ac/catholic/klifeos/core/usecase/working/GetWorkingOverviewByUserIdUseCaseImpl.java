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
import org.jspecify.annotations.NonNull;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetWorkingOverviewByUserIdUseCaseImpl implements GetWorkingOverviewByUserIdUseCase {
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);

    private final WorkingContractPort workingContractPort;
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;
    private final TaxRatePort taxRatePort;

    @Override
    public WorkingOverviewResult execute(Long userId, YearMonth inputYearMonth) {
        List<WorkingContract> workingContracts = workingContractPort.getAllByUserId(userId);
        if (workingContracts.isEmpty()) {
            return new WorkingOverviewResult(List.of(), 0, inputYearMonth);
        }

        LocalDate now = LocalDate.now();

        Map<Long, List<WorkRecord>> allRecordsByContract = extractWorkRecordsByContract(workingContracts, now);

        Set<LocalDate> holidays = getHolidaySet(inputYearMonth);
        TaxRates taxRates = taxRatePort.getTaxRates();

        List<WorkingContractOverviewResult> workingContractResults = workingContracts.stream()
                .map(contract -> {
                    List<WorkRecord> workRecords = allRecordsByContract.getOrDefault(contract.getId(), List.of());
                    return buildContractOverviewResult(contract, workRecords, holidays, taxRates);
                })
                .toList();

        return new WorkingOverviewResult(workingContractResults, workingContracts.size(), inputYearMonth);
    }

    private @NonNull Map<Long, List<WorkRecord>> extractWorkRecordsByContract(
            List<WorkingContract> workingContracts,
            LocalDate now) {
        // 1. Phân loại Hợp đồng theo Target YearMonth
        // Kết quả sẽ là Map: { 2023-09: [Contract A], 2023-10: [Contract B, Contract C] }
        Map<YearMonth, List<WorkingContract>> contractsByTargetMonth = workingContracts.stream()
                .collect(Collectors.groupingBy(contract -> contract.getTargetWorkMonth(now)));

        // 2. Fetch WorkRecords theo từng nhóm Tháng (Batch Query)
        Map<Long, List<WorkRecord>> allRecordsByContract = new HashMap<>();

        for (Map.Entry<YearMonth, List<WorkingContract>> entry : contractsByTargetMonth.entrySet()) {
            YearMonth targetMonth = entry.getKey();
            List<Long> contractIdsInThisMonth = entry.getValue().stream()
                    .map(WorkingContract::getId)
                    .toList();

            // Lấy records cho nhóm hợp đồng này trong targetMonth
            List<WorkRecord> records = workRecordPort.getThisMonthWorkRecordsByContractIds(
                    contractIdsInThisMonth, targetMonth);

            // Group lại theo contractId và nhét vào Map tổng
            Map<Long, List<WorkRecord>> groupedRecords = records.stream()
                    .collect(Collectors.groupingBy(r -> r.getContract().getId()));

            allRecordsByContract.putAll(groupedRecords);
        }
        return allRecordsByContract;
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
        BigDecimal juHyuSuDang = contract.getJuHyuSuDang(workRecords);

        BigDecimal grossSalary = contract.getGrossSalary(workRecords)
                .add(juHyuSuDang);

        BigDecimal totalTax = calculateTotalTax(grossSalary, command.taxSummary(), taxRates);
        BigDecimal netSalary = grossSalary.subtract(totalTax);

        result.setNetSalary(netSalary);
        result.setThisMonthWorkLastDate(getLastWorkingDay(workRecords));

        return result;
    }

    protected static CalculateWageCommand convertToCommand(WorkingContract contract) {
        return new CalculateWageCommand(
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
                )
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

/*
độ phân tán của ngày nhận lương (Pay Day) so với ngày hôm nay. 03/10/2026 làm ví dụ:

Trường hợp 1: Hợp đồng 27, 28     nhận lương mùng 1 hoặc mùng 2 (Đã qua so với mùng 3  Target: tháng 10)
              Hợp đồng 23, 25, 26 nhận lương mùng 10 (Chưa tới so với mùng 3 Target: tháng 9).
              Hệ thống chia làm 2 nhóm (tháng 9 và tháng 10). Vòng lặp chạy 2 lần ->  Sinh ra 2 câu query.

Trường hợp 2  Giả sử sang ngày mai, user này xóa mấy cái hợp đồng mùng 1 đi,
              chỉ còn lại các hợp đồng nhận lương mùng 10 và 15.
              Vì mùng 4/10 vẫn nhỏ hơn mùng 10 và 15, tất cả các hợp đồng đều đồng loạt tính lương cho tháng 9.
              Hệ thống lúc này gom lại thành đúng 1 nhóm (Tháng 9)
              Vòng lặp chạy 1 lần sinh ra 1 câu query duy nhất.
 */