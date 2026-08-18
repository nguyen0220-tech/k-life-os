package kr.ac.catholic.klifeos.adapter.in.web.mapperweb;

import kr.ac.catholic.klifeos.adapter.in.dto.RegistryRequest;
import kr.ac.catholic.klifeos.adapter.in.dto.UpdateStudyRequest;
import kr.ac.catholic.klifeos.adapter.in.dto.WorkingContractRequest;
import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.core.command.RegistryCommand;
import kr.ac.catholic.klifeos.core.command.UpdateStudyCommand;
import kr.ac.catholic.klifeos.core.command.WorkingContractCommand;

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

        return new WorkingContractCommand(
                request.getWorkingPlace(),
                request.getNote(),
                request.getBaseWage(),
                request.getPayType(),
                request.getPayCycle(),
                request.getPayDayOfMonth(),
                request.getIsEndOfMonthPay(),
                request.getPayDayOfWeek(),
                request.getWeekendRate(),
                request.getHolidayRate(),
                request.getNightShiftRate(),
                request.getOvertimeRate(),
                request.isPaidBreak(),
                request.isEligibleForWeeklyHolidayAllowance(),
                request.isNationalPension(),
                request.isHealthInsurance(),
                request.isEmploymentInsurance(),
                request.isAccidentInsurance(),
                request.isHasIncomeTax(),
                request.isHasLocalIncomeTax(),
                request.getManualEntry(),
                request.getManualEntryDesc()
        );
    }
}
