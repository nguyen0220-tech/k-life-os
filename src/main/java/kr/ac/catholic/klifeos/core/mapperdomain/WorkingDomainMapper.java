package kr.ac.catholic.klifeos.core.mapperdomain;

import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;

import java.time.YearMonth;

public class WorkingDomainMapper {
    public static WorkingContractResult toWorkingOverviewResult(WorkingContract workingContract) {
        int lastDay = YearMonth.now().lengthOfMonth();
        boolean isEndDayOfMonth = workingContract.getIsEndOfMonthPay();
        Integer payDayOfMonth = isEndDayOfMonth ? lastDay : workingContract.getPayDayOfMonth();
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
}
