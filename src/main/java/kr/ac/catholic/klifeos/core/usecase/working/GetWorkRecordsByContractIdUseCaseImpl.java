package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.command.TaxSummary;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import kr.ac.catholic.klifeos.core.mapperdomain.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.result.MonthlyWorkRecordSummaryResult;
import kr.ac.catholic.klifeos.core.result.TaxRates;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkRecordsByContractIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.TaxRatePort;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetWorkRecordsByContractIdUseCaseImpl implements GetWorkRecordsByContractIdUseCase {
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);

    private final TaxRatePort taxRatePort;
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;

    @Override
    public MonthlyWorkRecordSummaryResult execute(Long contractId, YearMonth yearMonth, CalculateWageCommand command) {
        List<WorkRecord> records = workRecordPort.getThisMonthWorkRecords(contractId, yearMonth);
        if (records.isEmpty()) {
            return new MonthlyWorkRecordSummaryResult(List.of(), BigDecimal.ZERO, BigDecimal.ZERO, 0);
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

        BigDecimal grossSalary = calculateGrossSalary(records, command.payType(), command.baseWage());
        long totalWorkTimeMinutes = calTotalWorkTimeMinutes(records);

        TaxSummary taxSummary = command.taxSummary();

        BigDecimal totalTax = calculateTotalTax(grossSalary, taxSummary, taxRatePort.getTaxRates());
        BigDecimal netSalary = grossSalary.subtract(totalTax);
        return new MonthlyWorkRecordSummaryResult(results, grossSalary, netSalary, totalWorkTimeMinutes);
    }

    private Set<LocalDate> getHolidaySet(YearMonth yearMonth) {
        LocalDate firstMonth = yearMonth.atDay(1);
        LocalDate lastMonth = yearMonth.atEndOfMonth();

        return holidayPort.getHolidaysFromDB(firstMonth, lastMonth).stream()
                .map(Holiday::getDate)
                .collect(Collectors.toSet());
    }

    private BigDecimal calculateGrossSalary(List<WorkRecord> records, PayType payType, BigDecimal baseWage) {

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
        return records.stream()
                .mapToLong(r -> r.getTotalMinutes() + r.getOvertimeMinutes())
                .sum();
    }

    private BigDecimal calculateTotalTax(BigDecimal grossSalary, TaxSummary taxSummary, TaxRates rates) {
        BigDecimal pension = BigDecimal.ZERO;  // 국민연금 (Quốc dân hưu trí)
        BigDecimal health = BigDecimal.ZERO;   // 건강보험 (Bảo hiểm y tế)
        BigDecimal longTermCare = BigDecimal.ZERO; // 장기요양보험 (Chăm sóc dài hạn)
        BigDecimal employment = BigDecimal.ZERO; // 고용보험 (Bảo hiểm thất nghiệp)
        BigDecimal incomeTax = BigDecimal.ZERO;  // 소득세 (Thuế TNCN)
        BigDecimal localTax = BigDecimal.ZERO;   // 지방소득세 (Thuế địa phương)
        BigDecimal manualEntry = BigDecimal.ZERO; // 기타 (Khấu trừ khác)

        if (taxSummary.nationalPension()) {
            pension = grossSalary.multiply(rates.nationalPension())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);
        }

        if (taxSummary.healthInsurance()) {
            health = grossSalary.multiply(rates.healthInsurance())
                    .divide(ONE_HUNDRED, 0, RoundingMode.DOWN);

            // Chăm sóc dài hạn tính dựa trên tiền BHYT (health)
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
            // Thuế địa phương tính dựa trên Thuế TNCN (incomeTax)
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
