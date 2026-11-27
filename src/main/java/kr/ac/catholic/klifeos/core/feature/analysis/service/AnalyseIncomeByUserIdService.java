
package kr.ac.catholic.klifeos.core.feature.analysis.service;

import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.exception.UnauthorizedException;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.IncomeAnalyticsResult;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.IncomeSummaryResult;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.MonthlyIncomeResult;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.WorkplaceIncomeResult;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.usecase.AnalyseIncomeByUserIdUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.feature.working.mapper.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.TaxRates;
import kr.ac.catholic.klifeos.core.feature.working.port.out.TaxRatePort;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkingContractPort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@UseCase
@RequiredArgsConstructor
public class AnalyseIncomeByUserIdService implements AnalyseIncomeByUserIdUseCase {
    private static final int MAX_RANGE_MONTH = 12;
    private static final int DECIMAL_SCALE = 2;
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);
    private static final String CURRENCY = "KRW";

    private final WorkingContractPort workingContractPort;
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;
    private final TaxRatePort taxRatePort;

    @Override
    public IncomeAnalyticsResult execute(Long userId, YearMonth from, YearMonth to) {
        validateInput(userId, from, to);

        // Lấy tất cả contract của user
        List<WorkingContract> workingContracts =
                workingContractPort.getAllByUserId(userId);

        if (workingContracts.isEmpty()) {
            return new IncomeAnalyticsResult(CURRENCY, null, null);
        }

        LocalDate fromDate = from.atDay(1);
        LocalDate today = LocalDate.now();
        LocalDate toDate = to.equals(YearMonth.from(today))
                ? today
                : to.atEndOfMonth();

        List<WorkRecord> workRecords =
                getWorkRecords(workingContracts, fromDate, toDate);

        Set<LocalDate> holidaySet = getHolidaySet(fromDate, toDate);

        // Map contractId -> WorkingContract
        Map<Long, WorkingContract> contractsById = workingContracts.stream()
                .collect(Collectors.toMap(
                        WorkingContract::getId,
                        contract -> contract
                ));

        // Map contractId -> CalculateWageCommand
        Map<Long, CalculateWageCommand> wageCommands = workingContracts.stream()
                .collect(Collectors.toMap(
                        WorkingContract::getId,
                        WorkingDomainMapper::convertToCommand
                ));

        // Gom nhóm trực tiếp theo YearMonth và contractId,
        // đồng thời cập nhật thời gian làm và tiền lương cho từng record.
        Map<YearMonth, Map<Long, List<WorkRecord>>> recordsByMonthAndContract =
                groupWorkRecordsByMonthAndContract(
                        workRecords,
                        contractsById,
                        wageCommands,
                        holidaySet
                );

        // Build danh sách tháng
        List<YearMonth> months = Stream.iterate(
                from,
                month -> !month.isAfter(to),
                month -> month.plusMonths(1)
        ).toList();

        TaxRates taxRates = taxRatePort.getTaxRates();

        List<MonthlyIncomeResult> monthlyIncomeResults = new ArrayList<>();

        // Duyệt từng tháng và tính thu nhập theo từng contract
        months.forEach(month -> {
            Map<Long, List<WorkRecord>> monthRecords =
                    recordsByMonthAndContract.getOrDefault(month, Map.of());

            List<WorkplaceIncomeResult> workplacesIncome = new ArrayList<>();

            workingContracts.forEach(contract -> {
                List<WorkRecord> recordList = monthRecords.getOrDefault(contract.getId(), List.of());

                WorkplaceIncomeResult workplace = buildWorkplaceIncomeResult(
                        contract, recordList, taxRates
                );

                workplacesIncome.add(workplace);
            });

            MonthlyIncomeResult monthlyIncome = buildMonthlyIncomeResult(
                    month, workplacesIncome
            );

            monthlyIncomeResults.add(monthlyIncome);
        });

        setChangeRateMonthly(monthlyIncomeResults);

        IncomeSummaryResult incomeSummaryResult =
                buildIncomeSummaryResult(monthlyIncomeResults);

        return new IncomeAnalyticsResult(
                CURRENCY,
                monthlyIncomeResults,
                incomeSummaryResult
        );
    }

    /**
     * Cập nhật dữ liệu WorkRecord và gom nhóm theo:
     * YearMonth -> contractId -> List<WorkRecord>
     */
    private Map<YearMonth, Map<Long, List<WorkRecord>>> groupWorkRecordsByMonthAndContract(
            List<WorkRecord> workRecords,
            Map<Long, WorkingContract> contractsById,
            Map<Long, CalculateWageCommand> wageCommands,
            Set<LocalDate> holidaySet) {

        Map<YearMonth, Map<Long, List<WorkRecord>>> result = new HashMap<>();

        for (WorkRecord record : workRecords) {
            Long contractId = record.getContract().getId();

            WorkingContract contract = contractsById.get(contractId);

            // Bỏ qua record không thuộc contract của user
            if (contract == null) {
                continue;
            }

            record.setWorkTimeDetails();
            boolean isHoliday = holidaySet.contains(record.getWorkingDay());
            record.setDailyWage(wageCommands.get(contractId), isHoliday);

            YearMonth yearMonth = YearMonth.from(record.getWorkingDay());

            result.computeIfAbsent(yearMonth, key -> new HashMap<>())
                    .computeIfAbsent(contractId, key -> new ArrayList<>())
                    .add(record);
        }

        return result;
    }

    private void validateInput(Long userId, YearMonth from, YearMonth to) {
        if (userId == null) {
            throw new UnauthorizedException("로그인해 주세요");
        }

        if (from == null || to == null) {
            throw new IllegalArgumentException("시작과 종료는 필수 함목입니다");
        }

        if (from.isAfter(to)) {
            throw new IllegalArgumentException("세월를 다시 확인하세요");
        }

        long totalMonths = ChronoUnit.MONTHS.between(from, to) + 1;
        if (totalMonths > MAX_RANGE_MONTH) {
            throw new IllegalArgumentException(
                    "최대 12개월까지 분석할 수 있습니다."
            );
        }
    }

    private List<WorkRecord> getWorkRecords(
            List<WorkingContract> contracts,
            LocalDate from,
            LocalDate to) {

        List<Long> contractIds = contracts.stream()
                .map(WorkingContract::getId)
                .toList();

        return workRecordPort.getWorkRecordsByContractIdsAndDateRange(
                contractIds,
                from,
                to
        );
    }

    private Set<LocalDate> getHolidaySet(LocalDate from, LocalDate to) {
        return holidayPort.getHolidaysFromDB(from, to).stream()
                .map(Holiday::getDate)
                .collect(Collectors.toSet());
    }

    private WorkplaceIncomeResult buildWorkplaceIncomeResult(
            WorkingContract contract,
            List<WorkRecord> records,
            TaxRates taxRates) {

        BigDecimal juHyuSuDang = contract.getJuHyuSuDang(records);

        BigDecimal grossSalary = contract.getGrossSalary(records)
                .add(juHyuSuDang);

        BigDecimal totalTax = contract.calculateTotalTax(
                grossSalary,
                taxRates.nationalPension(),
                taxRates.healthInsurance(),
                taxRates.longTermCare(),
                taxRates.employmentInsurance(),
                taxRates.mockIncomeTax(),
                taxRates.localIncomeTax()
        );

        BigDecimal netSalary = grossSalary.subtract(totalTax);

        long workMinutes = records.stream()
                .mapToLong(r -> r.getTotalMinutes() + r.getOvertimeMinutes())
                .sum();

        return new WorkplaceIncomeResult(
                contract.getId(),
                contract.getWorkingPlace(),
                netSalary,
                workMinutes
        );
    }

    private MonthlyIncomeResult buildMonthlyIncomeResult(
            YearMonth month,
            List<WorkplaceIncomeResult> workplacesIncome) {

        MonthlyIncomeResult result = new MonthlyIncomeResult();

        result.setYearMonth(month);

        result.setTotalIncome(workplacesIncome.stream()
                .map(WorkplaceIncomeResult::getIncome)
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        result.setTotalWorkMinutes(workplacesIncome.stream()
                .mapToLong(WorkplaceIncomeResult::getWorkMinutes)
                .sum());

        // Tháng hiện tại là tháng có dữ liệu ước tính
        result.setEstimated(month.equals(YearMonth.now()));

        result.setWorkplaces(workplacesIncome);

        return result;
    }

    private void setChangeRateMonthly(
            List<MonthlyIncomeResult> monthlyIncomeResults) {

        for (int i = 0; i < monthlyIncomeResults.size(); i++) {
            if (i == 0) {
                // Tháng đầu tiên không có tháng trước để so sánh
                monthlyIncomeResults.get(i).setChangeRate(null);
                continue;
            }

            BigDecimal currentIncome =
                    monthlyIncomeResults.get(i).getTotalIncome();

            BigDecimal previousIncome =
                    monthlyIncomeResults.get(i - 1).getTotalIncome();

            // Không thể tính tỷ lệ nếu thu nhập tháng trước bằng 0
            if (previousIncome.compareTo(BigDecimal.ZERO) == 0) {
                monthlyIncomeResults.get(i).setChangeRate(null);
                continue;
            }

            BigDecimal changeRate = currentIncome
                    .subtract(previousIncome)
                    .multiply(ONE_HUNDRED)
                    .divide(previousIncome, DECIMAL_SCALE, RoundingMode.HALF_EVEN);

            monthlyIncomeResults.get(i).setChangeRate(changeRate);
        }
    }

    private IncomeSummaryResult buildIncomeSummaryResult(
            List<MonthlyIncomeResult> monthlyIncomeResults) {

        IncomeSummaryResult result = new IncomeSummaryResult();

        BigDecimal totalIncome = monthlyIncomeResults.stream()
                .map(MonthlyIncomeResult::getTotalIncome)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        result.setTotalIncome(totalIncome);

        result.setAverageMonthlyIncome(
                totalIncome.divide(
                        BigDecimal.valueOf(monthlyIncomeResults.size()), DECIMAL_SCALE, RoundingMode.HALF_UP
                )
        );

        result.setBestMonth(
                monthlyIncomeResults.stream()
                        .max(Comparator.comparing(
                                MonthlyIncomeResult::getTotalIncome
                        ))
                        .map(MonthlyIncomeResult::getYearMonth)
                        .orElse(null)
        );

        return result;
    }
}
