package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.WorkingWebMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataHolidayRepository;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.result.WorkingOverviewResult;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkRecordsByContractIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingContractByIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingOverviewByUserIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class WorkingResolver {
    private final GetWorkingContractByIdUseCase getWorkingContractByIdUseCase;
    private final GetWorkingOverviewByUserIdUseCase getWorkingOverviewByUserIdUseCase;
    private final GetWorkRecordsByContractIdUseCase getWorkRecordsByContractIdUseCase;
    private final SDataHolidayRepository sDataHolidayRepository;

    @QueryMapping
    public WorkingOverview workingContracts(@AuthenticationPrincipal Long userId) {
        WorkingOverviewResult result = getWorkingOverviewByUserIdUseCase.execute(userId);
        List<WorkingContractDTO> workingContractDTOS = result.getWorkingContractResults().stream()
                .map(WorkingWebMapper::workingContractDTO)
                .toList();

        return new WorkingOverview(
                workingContractDTOS,
                result.getTotalJobs(),
                result.getThisMonth());
    }

    @QueryMapping
    public WorkingContractDTO workingContract(
            @AuthenticationPrincipal Long userId,
            @Argument Long id) {
        WorkingContractResult result = getWorkingContractByIdUseCase.execute(userId, id);
        return WorkingWebMapper.workingContractDTO(result);
    }

    @SchemaMapping(typeName = "WorkingContract")
    public WorkingTargetDTO target(WorkingContractDTO workingContract) {
        return workingContract.getTarget();
    }

    @SchemaMapping(typeName = "WorkingContract")
    public WorkRecordListDTO thisMonthWorkRecords(
            WorkingContractDTO workingContract,
            @Argument YearMonth yearMonth) {
        Long workingContractId = workingContract.getId();

        List<WorkRecordResult> results = getWorkRecordsByContractIdUseCase
                .execute(workingContractId, yearMonth);

        List<WorkRecordDTO> recordDTOS = results.stream()
                .map(WorkingWebMapper::toWorkRecordDTO)
                .peek(record -> {
                    BigDecimal wage = calcularyThisDay(workingContract, record);
                    record.setWage(wage);
                })
                .toList();

        BigDecimal totalSalary = BigDecimal.ZERO;
        return new WorkRecordListDTO(recordDTOS, totalSalary);

    }

    private BigDecimal calcularyThisDay(WorkingContractDTO contract, WorkRecordDTO workRecord) {
        WorkingTargetDTO target = contract.getTarget();
        if (target instanceof DailyWorkingDTO) {
            return contract.getBaseWage();
        } else if (target instanceof WeeklyWorkingDTO weekly) {
            return calculateGrossWage(
                    contract.isPaidBreak(),
                    contract.getBaseWage(),
                    weekly.getWeekendRate(),
                    weekly.getHolidayRate(),
                    weekly.getNightShiftRate(),
                    weekly.getOvertimeRate(),
                    workRecord);
        } else {
            MonthlyWorkingDTO monthlyTarget = (MonthlyWorkingDTO) target;
            return calculateWageByPayTyeByMonthly(monthlyTarget, contract, workRecord);
        }
    }

    private BigDecimal calculateWageByPayTyeByMonthly(
            MonthlyWorkingDTO monthly,
            WorkingContractDTO contract,
            WorkRecordDTO workRecord) {

        switch (monthly.getPayType()) {
            case HOURLY -> {
                return calculateGrossWage(
                        contract.isPaidBreak(),
                        contract.getBaseWage(),
                        monthly.getWeekendRate(),
                        monthly.getHolidayRate(),
                        monthly.getNightShiftRate(),
                        monthly.getOvertimeRate(),
                        workRecord);
            }

            case DAILY -> {
                return contract.getBaseWage();
            }
            case MONTHLY -> {
                return BigDecimal.ZERO;
            }

            default -> throw new IllegalArgumentException("Unknown monthly pay type");
        }
    }

    private static final BigDecimal BASE_RATE_PERCENTAGE = new BigDecimal("100");
    private static final BigDecimal WAGE_CALCULATION_DIVISOR = BASE_RATE_PERCENTAGE.multiply(BigDecimal.valueOf(60));

    public BigDecimal calculateGrossWage(
            boolean isPaidBreak,
            BigDecimal hourlyWage,
            BigDecimal weekendRate,
            BigDecimal holidayRate,
            BigDecimal nightShiftRate,
            BigDecimal overtimeRate,
            WorkRecordDTO workRecord) {

        LocalDate workDay = workRecord.getWorkDay();
        boolean isWeekend = isWeekend(workDay);
        boolean isHoliday = isHoliday(workDay);

        long normalMinutes = workRecord.getNormalMinutes();
        long nightMinutes = workRecord.getNightMinutes();
        long overtimeMinutes = workRecord.getOvertimeMinutes() != null ? workRecord.getOvertimeMinutes() : 0L;

        // 1. Xử lý thời gian nghỉ có lương
        if (isPaidBreak) {
            normalMinutes += workRecord.getBreakNormalMinutes();
            nightMinutes += workRecord.getBreakNightMinutes();
        }

        // 2. Xác định hệ số áp dụng cho từng khoảng thời gian
        BigDecimal baseDayRate = determineBaseDayRate(isWeekend, isHoliday, weekendRate, holidayRate);
        BigDecimal nightRate = baseDayRate.add(nightShiftRate).subtract(BASE_RATE_PERCENTAGE);
        BigDecimal otRate = baseDayRate.add(overtimeRate).subtract(BASE_RATE_PERCENTAGE);

        // 3. Tính toán tiền lương thô cho từng phần
        BigDecimal normalWage = calculateSegmentWage(hourlyWage, baseDayRate, normalMinutes);
        BigDecimal nightWage = calculateSegmentWage(hourlyWage, nightRate, nightMinutes);
        BigDecimal overtimeWage = calculateSegmentWage(hourlyWage, otRate, overtimeMinutes);

        // 4. Tổng hợp và làm tròn kết quả
        BigDecimal totalRawWage = normalWage.add(nightWage).add(overtimeWage);
        return totalRawWage.divide(WAGE_CALCULATION_DIVISOR, 0, RoundingMode.HALF_UP);
    }

    private boolean isWeekend(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    private boolean isHoliday(LocalDate date) {
        // TODO: Tối ưu query, nên truyền danh sách holidays của tháng vào thay vì gọi DB findAll() mỗi lần tính
        return sDataHolidayRepository.findAll().stream()
                .anyMatch(h -> h.getDate().equals(date));
    }

    private BigDecimal determineBaseDayRate(boolean isWeekend, boolean isHoliday,
                                            BigDecimal weekendRate, BigDecimal holidayRate) {
        if (isHoliday && isWeekend) {
            return holidayRate.max(weekendRate);
        } else if (isHoliday) {
            return holidayRate;
        } else if (isWeekend) {
            return weekendRate;
        }
        return BASE_RATE_PERCENTAGE;
    }

    private BigDecimal calculateSegmentWage(BigDecimal hourlyWage, BigDecimal rate, long minutes) {
        if (minutes <= 0) {
            return BigDecimal.ZERO;
        }
        return hourlyWage.multiply(rate).multiply(BigDecimal.valueOf(minutes));
    }
}
