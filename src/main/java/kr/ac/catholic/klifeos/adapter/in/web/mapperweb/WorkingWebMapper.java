package kr.ac.catholic.klifeos.adapter.in.web.mapperweb;

import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.core.domain.TaxPolicy;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractOverviewResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractSummaryResult;

import java.time.DayOfWeek;
import java.util.List;


public class WorkingWebMapper {

    public static WorkingContractDTO workingContractDTO(WorkingContractResult result) {
        WorkingTargetDTO targetDTO = getTarget(result);

        return new WorkingContractDTO(
                result.getId(),
                result.getUserId(),
                result.getWorkingPlace(),
                result.getNote(),
                result.getPayCycle(),
                result.getBaseWage(),
                result.isPaidBreak(),
                result.isNationalPension(), result.isHealthInsurance(), result.isEmploymentInsurance(), result.isAccidentInsurance(),
                result.isHasIncomeTax(), result.isHasLocalIncomeTax(), result.getManualEntry(), result.getManualEntryDesc(), result.getCreatedAt(),
                targetDTO);
    }

    private static WorkingTargetDTO getTarget(WorkingContractResult result) {
        PayCycle payCycle = result.getPayCycle();
        return switch (payCycle) {
            case DAILY -> new DailyWorkingDTO(result.getPayType());
            case WEEKLY -> new WeeklyWorkingDTO(
                    result.getPayType(),
                    result.getPayDayOfWeek(),
                    result.getWeekendRate(),
                    result.getHolidayRate(),
                    result.getNightShiftRate(),
                    result.getOvertimeRate(),
                    result.isEligibleForWeeklyHolidayAllowance(),
                    result.getContractualWorkingDays());
            case MONTHLY -> new MonthlyWorkingDTO(
                    result.getPayType(),
                    result.isEndOfMonthPay(),
                    result.getPayDayOfMonth(),
                    result.getWeekendRate(),
                    result.getHolidayRate(),
                    result.getNightShiftRate(),
                    result.getOvertimeRate(),
                    result.isEligibleForWeeklyHolidayAllowance(),
                    result.getContractualWorkingDays());
        };
    }

    public static WorkingContractOverviewDTO workingContractOverviewDTO(WorkingContractOverviewResult result) {
        WorkingContractOverviewDTO overviewDTO = new WorkingContractOverviewDTO();
        overviewDTO.setId(result.getId());
        overviewDTO.setWorkingPlace(result.getWorkingPlace());
        overviewDTO.setNote(result.getNote());
        overviewDTO.setPayCycle(result.getPayCycle());
        overviewDTO.setThisMonthWorkLastDate(result.getThisMonthWorkLastDate());
        overviewDTO.setNetSalary(result.getNetSalary());
        overviewDTO.setTarget(getTarget(result));

        return overviewDTO;
    }

    public static WorkingContract toWorkingContract(WorkingContractDTO dto) {
        WorkingContract contract = new WorkingContract();
        contract.setPayCycle(dto.getPayCycle());
        contract.setBaseWage(dto.getBaseWage());
        WorkingTargetDTO target = dto.getTarget();
        if (target instanceof DailyWorkingDTO daily) {
            contract.setPayType(daily.getPayType());
            contract.setWeekendRate(null);
            contract.setHolidayRate(null);
            contract.setNightShiftRate(null);
            contract.setOvertimeRate(null);
            contract.setEligibleForWeeklyHolidayAllowance(false);
            contract.setContractualWorkingDays(null);
        } else if (target instanceof WeeklyWorkingDTO weekly) {
            contract.setPayType(weekly.getPayType());
            contract.setWeekendRate(weekly.getWeekendRate());
            contract.setHolidayRate(weekly.getHolidayRate());
            contract.setNightShiftRate(weekly.getNightShiftRate());
            contract.setOvertimeRate(weekly.getOvertimeRate());
            contract.setEligibleForWeeklyHolidayAllowance(weekly.isEligibleForWeeklyHolidayAllowance());
            contract.setContractualWorkingDays(weekly.getContractualWorkingDays());
        } else if (target instanceof MonthlyWorkingDTO monthly) {
            contract.setPayType(monthly.getPayType());
            contract.setWeekendRate(monthly.getWeekendRate());
            contract.setHolidayRate(monthly.getHolidayRate());
            contract.setNightShiftRate(monthly.getNightShiftRate());
            contract.setOvertimeRate(monthly.getOvertimeRate());
            contract.setEligibleForWeeklyHolidayAllowance(monthly.isEligibleForWeeklyHolidayAllowance());
            contract.setContractualWorkingDays(monthly.getContractualWorkingDays());
        }
        contract.setPaidBreak(dto.isPaidBreak());
        TaxPolicy taxPolicy = new TaxPolicy(
                dto.isNationalPension(),
                dto.isHealthInsurance(),
                dto.isAccidentInsurance(),
                dto.isEmploymentInsurance(),
                dto.isHasIncomeTax(),
                dto.isHasLocalIncomeTax(),
                dto.getManualEntry(),
                dto.getManualEntryDesc()
        );
        contract.setTaxPolicy(taxPolicy);

        return contract;
    }

    private static PayDayTarget getTarget(WorkingContractOverviewResult result) {
        PayCycle payCycle = result.getPayCycle();
        switch (payCycle) {
            case DAILY -> {
                return new PayDayDaily(result.getPayType());
            }
            case WEEKLY -> {
                return new PayDayWeekly(result.getPayDayOfWeek());
            }

            case MONTHLY -> {
                return new PayDayMonthly(result.getPayDayOfMonth());
            }
        }
        return null;
    }

    record PayDayDaily(PayType payType) implements PayDayTarget {
    }

    record PayDayWeekly(DayOfWeek payDayOfWeek) implements PayDayTarget {
    }

    record PayDayMonthly(int payDayOfMonth) implements PayDayTarget {
    }

    public static WorkRecordDTO toWorkRecordDTO(WorkRecordResult result) {
        WorkRecordDTO workRecordDTO = new WorkRecordDTO();
        workRecordDTO.setId(result.getId());
        workRecordDTO.setStartTime(result.getStartTime());
        workRecordDTO.setEndTime(result.getEndTime());
        workRecordDTO.setWorkDay(result.getWorkingDay());
        workRecordDTO.setBreakStartTime(result.getBreakStartTime());
        workRecordDTO.setBreakEndTime(result.getBreakEndTime());
        workRecordDTO.setOvertimeMinutes(result.getOvertimeMinutes());
        workRecordDTO.setNote(result.getNote());
        workRecordDTO.setTotalMinutes(result.getTotalMinutes());
        workRecordDTO.setNormalMinutes(result.getNormalMinutes());
        workRecordDTO.setNightMinutes(result.getNightMinutes());
        workRecordDTO.setBreakNormalMinutes(result.getBreakNormalMinutes());
        workRecordDTO.setBreakNightMinutes(result.getBreakNightMinutes());
        workRecordDTO.setWage(result.getWage());

        return workRecordDTO;
    }

    public static List<WorkSummaryDTO> toWorkSummaryDTO(List<WorkingContractSummaryResult> results) {
        return results.stream()
                .map(r -> new WorkSummaryDTO(
                        r.id(),
                        r.workingPlace(),
                        r.grossSalary(),
                        r.totalWorkTimeMinutes(),
                        toListWorkRecordDTO(r.recordResults())))
                .toList();
    }

    private static List<WorkRecordDTO> toListWorkRecordDTO(List<WorkRecordResult> results) {
        return results.stream()
                .map(WorkingWebMapper::toWorkRecordDTO)
                .toList();
    }
}