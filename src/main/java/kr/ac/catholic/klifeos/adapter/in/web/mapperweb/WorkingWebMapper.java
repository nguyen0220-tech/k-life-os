package kr.ac.catholic.klifeos.adapter.in.web.mapperweb;

import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractOverviewResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;

import java.time.DayOfWeek;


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
}