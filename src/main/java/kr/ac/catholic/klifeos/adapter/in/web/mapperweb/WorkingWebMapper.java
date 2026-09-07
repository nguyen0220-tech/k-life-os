package kr.ac.catholic.klifeos.adapter.in.web.mapperweb;

import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;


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
            case WEEKLY ->
                    new WeeklyWorkingDTO(result.getPayType(), result.getPayDayOfWeek(), result.getWeekendRate(), result.getHolidayRate(), result.getNightShiftRate(), result.getOvertimeRate(), result.isEligibleForWeeklyHolidayAllowance());
            case MONTHLY ->
                    new MonthlyWorkingDTO(result.getPayType(), result.isEndOfMonthPay(), result.getPayDayOfMonth(), result.getWeekendRate(), result.getHolidayRate(), result.getNightShiftRate(), result.getOvertimeRate(), result.isEligibleForWeeklyHolidayAllowance());
        };
    }

    public static WorkRecordDTO toWorkRecordDTO(WorkRecordResult result) {
        WorkRecordDTO workRecordDTO = new WorkRecordDTO();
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