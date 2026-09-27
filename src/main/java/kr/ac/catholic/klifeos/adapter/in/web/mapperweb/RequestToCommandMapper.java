package kr.ac.catholic.klifeos.adapter.in.web.mapperweb;

import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.core.command.*;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;

import java.math.BigDecimal;

public class RequestToCommandMapper {
    public static RegistryCommand toRegistryCommand(RegistryRequest request) {

        return new RegistryCommand(
                HelperUtils.normalizeString(request.getUsername()),
                HelperUtils.normalizeString(request.getPassword()),
                request.getEmail(),
                request.getPhone(),
                HelperUtils.toUpperCase(request.getFirstName()),
                HelperUtils.toUpperCase(request.getLastName()),
                request.getVisa(),
                request.getVisaExpire(),
                request.getTopikLevel(),
                request.getTopikExpire(),
                request.getGpa(),
                request.getAcademicYear(),
                request.getCertifiedUniversity()
        );
    }

    public static UpdateStudyCommand toUpdateStudyCommand(UpdateStudyRequest request) {

        return new UpdateStudyCommand(
                request.getTopikLevel(),
                request.getTopikExpire(),
                request.getGpa(),
                request.getAcademicYear(),
                request.getCertifiedUniversity());
    }

    public static WorkingContractCommand toWorkingContractCommand(WorkingContractRequest request) {
        // 1. Kiểm tra từng loại Request con bằng instanceof
        if (request instanceof DailyWorkingContractRequest dailyReq) {
            DailyWorkingContractCommand command = new DailyWorkingContractCommand();
            mapCommonFields(dailyReq, command);
            // Map thêm các trường riêng của Daily (nếu có)
            return command;

        } else if (request instanceof WeeklyWorkingContractRequest weeklyReq) {
            WeeklyWorkingContractCommand command = new WeeklyWorkingContractCommand();
            mapCommonFields(weeklyReq, command);
            // Map các trường riêng của Weekly
            command.setPaidBreak(weeklyReq.isPaidBreak());
            command.setPayDayOfWeek(weeklyReq.getPayDayOfWeek());
            command.setEligibleForWeeklyHolidayAllowance(weeklyReq.isEligibleForWeeklyHolidayAllowance());
            command.setContractualWorkingDays(weeklyReq.getContractualWorkingDays());
            command.setWeekendRate(weeklyReq.getWeekendRate());
            command.setHolidayRate(weeklyReq.getHolidayRate());
            command.setNightShiftRate(weeklyReq.getNightShiftRate());
            command.setOvertimeRate(weeklyReq.getOvertimeRate());
            return command;

        } else if (request instanceof MonthlyWorkingContractRequest monthlyReq) {
            MonthlyWorkingContractCommand command = new MonthlyWorkingContractCommand();
            mapCommonFields(monthlyReq, command);
            // Map các trường riêng của Monthly
            command.setPaidBreak(monthlyReq.isPaidBreak());
            command.setPayType(monthlyReq.getPayType());
            command.setEndOfMonthPay(monthlyReq.isEndOfMonthPay());
            command.setEligibleForWeeklyHolidayAllowance(monthlyReq.isEligibleForWeeklyHolidayAllowance());
            command.setContractualWorkingDays(monthlyReq.getContractualWorkingDays());
            command.setPayDayOfMonth(monthlyReq.getPayDayOfMonth());
            command.setWeekendRate(monthlyReq.getWeekendRate());
            command.setHolidayRate(monthlyReq.getHolidayRate());
            command.setNightShiftRate(monthlyReq.getNightShiftRate());
            command.setOvertimeRate(monthlyReq.getOvertimeRate());
            return command;
        }

        throw new IllegalArgumentException("Không hỗ trợ loại hợp đồng này: " + request.getClass());
    }

    // 2. map các trường chung từ class cha
    private static void mapCommonFields(WorkingContractRequest request, WorkingContractCommand command) {
        command.setWorkingPlace(request.getWorkingPlace());
        command.setNote(request.getNote());
        command.setBaseWage(request.getBaseWage());
        command.setPayCycle(request.getPayCycle());

        // Bảo hiểm & Thuế
        command.setNationalPension(request.isNationalPension());
        command.setHealthInsurance(request.isHealthInsurance());
        command.setEmploymentInsurance(request.isEmploymentInsurance());
        command.setAccidentInsurance(request.isAccidentInsurance());
        command.setHasIncomeTax(request.isHasIncomeTax());
        command.setHasLocalIncomeTax(request.isHasLocalIncomeTax());
        command.setManualEntry(request.getManualEntry());
        command.setManualEntryDesc(request.getManualEntryDesc());
    }

    public static WorkRecordCommand toWorkRecordCommand(WorkRecordRequest request) {
        return new WorkRecordCommand(
                request.getWorkingContractId(),
                request.getStartTime(),
                request.getEndTime(),
                request.getWorkingDay(),
                request.getBreakStartTime(),
                request.getBreakEndTime(),
                request.getOvertimeMinutes(),
                request.getNote()
        );
    }


    public static CalculateWageCommand convertToCalculateDailyWageCommand(WorkingContractDTO workingContract) {
        TaxSummary taxSummary = new TaxSummary(
                workingContract.isNationalPension(), workingContract.isHealthInsurance(),
                workingContract.isEmploymentInsurance(), workingContract.isHasIncomeTax(),
                workingContract.isHasLocalIncomeTax(), workingContract.getManualEntry());

        PayCycle payCycle = workingContract.getPayCycle();
        WorkingTargetDTO target = workingContract.getTarget();
        BigDecimal baseWage = workingContract.getBaseWage();
        boolean isPaidBreak = workingContract.isPaidBreak();

        if (target instanceof DailyWorkingDTO) {
            return new CalculateWageCommand(
                    payCycle,
                    PayType.DAILY,
                    baseWage,
                    isPaidBreak,
                    null, null, null, null,
                    taxSummary,
                    false,
                    null
            );
        } else if (target instanceof WeeklyWorkingDTO weekly) {
            return new CalculateWageCommand(
                    payCycle,
                    weekly.getPayType(),
                    baseWage,
                    isPaidBreak,
                    weekly.getWeekendRate(),
                    weekly.getHolidayRate(),
                    weekly.getNightShiftRate(),
                    weekly.getOvertimeRate(),
                    taxSummary,
                    weekly.isEligibleForWeeklyHolidayAllowance(),
                    weekly.getContractualWorkingDays()
            );
        } else {
            MonthlyWorkingDTO monthly = (MonthlyWorkingDTO) target;
            return new CalculateWageCommand(
                    payCycle,
                    monthly.getPayType(),
                    baseWage,
                    isPaidBreak,
                    monthly.getWeekendRate(),
                    monthly.getHolidayRate(),
                    monthly.getNightShiftRate(),
                    monthly.getOvertimeRate(),
                    taxSummary,
                    monthly.isEligibleForWeeklyHolidayAllowance(),
                    monthly.getContractualWorkingDays()
            );
        }
    }

    public static UpdateWorkingContractCommand toUpdateWorkingContractCommand(UpdateWorkingContractRequest request) {
        return new UpdateWorkingContractCommand(
                request.getWorkingPlace(),
                request.getNote()
        );
    }

    public static UpdateWorkRecordCommand toUpdateWorkRecordCommand(UpdateWorkRecordRequest request) {
        return new UpdateWorkRecordCommand(
                request.getStartTime(),
                request.getEndTime(),
                request.getBreakStartTime(),
                request.getBreakEndTime(),
                request.getOvertimeMinutes(),
                request.getNote()
        );
    }

    public static ChangePasswordCommand toChangePasswordCommand(ChangePasswordRequest request) {
        return new ChangePasswordCommand(
                request.getOldPassword(),
                request.getNewPassword(),
                request.getConfirmPassword()
        );
    }
}
