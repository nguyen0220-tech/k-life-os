package kr.ac.catholic.klifeos.core.mapperdomain;

import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;

import java.time.YearMonth;

public class WorkingDomainMapper {
    public static WorkingContractResult toWorkingContractResult(WorkingContract workingContract) {
        int lastDay = YearMonth.now().lengthOfMonth();
        boolean isEndDayOfMonth = workingContract.isEndOfMonthPay();
        Integer payDayOfMonth;

        if (workingContract.getPayCycle() == PayCycle.MONTHLY) {
            payDayOfMonth = isEndDayOfMonth ? lastDay : workingContract.getPayDayOfMonth();
        } else payDayOfMonth = null;

        return new WorkingContractResult(
                workingContract.getId(),
                workingContract.getUser().getId(),
                workingContract.getWorkingPlace(),
                workingContract.getNote(),
                workingContract.getPayType(),
                workingContract.getPayCycle(),
                isEndDayOfMonth,
                payDayOfMonth,
                workingContract.getPayDayOfWeek(),
                workingContract.getBaseWage(),
                workingContract.getWeekendRate(),
                workingContract.getHolidayRate(),
                workingContract.getNightShiftRate(),
                workingContract.getOvertimeRate(),
                workingContract.isPaidBreak(),
                workingContract.isEligibleForWeeklyHolidayAllowance(),
                workingContract.getTaxPolicy().isNationalPension(),
                workingContract.getTaxPolicy().isHealthInsurance(),
                workingContract.getTaxPolicy().isEmploymentInsurance(),
                workingContract.getTaxPolicy().isAccidentInsurance(),
                workingContract.getTaxPolicy().isHasIncomeTax(),
                workingContract.getTaxPolicy().isHasLocalIncomeTax(),
                workingContract.getTaxPolicy().getManualEntry(),
                workingContract.getTaxPolicy().getManualEntryDesc(),
                workingContract.getCreatedAt());
    }

    public static WorkRecordResult toWorkRecordResult(WorkRecord workRecord) {
        return new WorkRecordResult(
                workRecord.getStartTime(),
                workRecord.getEndTime(),
                workRecord.getWorkingDay(),
                workRecord.getBreakStartTime(),
                workRecord.getBreakEndTime(),
                workRecord.getOvertimeMinutes(),
                workRecord.getNote(),
                workRecord.getTotalMinutes(),
                workRecord.getNormalMinutes(),
                workRecord.getNightMinutes(),
//                workRecord.getShiftOvertimeMinutes(),
                workRecord.getBreakNormalMinutes(),
                workRecord.getBreakNightMinutes(),
                workRecord.getWage()
        );
    }
}
