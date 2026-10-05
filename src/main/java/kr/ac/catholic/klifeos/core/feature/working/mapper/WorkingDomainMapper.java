package kr.ac.catholic.klifeos.core.feature.working.mapper;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.TaxSummary;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingContractOverviewResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingContractResult;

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
                workingContract.getContractualWorkingDays(),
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
                workRecord.getId(),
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
                workRecord.getBreakNormalMinutes(),
                workRecord.getBreakNightMinutes(),
                workRecord.getWage()
        );
    }

    public static WorkingContractOverviewResult workingContractOverviewResult(WorkingContract contract) {
        WorkingContractOverviewResult result = new WorkingContractOverviewResult();

        int lastDay = YearMonth.now().lengthOfMonth();
        boolean isEndDayOfMonth = contract.isEndOfMonthPay();
        Integer payDayOfMonth;

        if (contract.getPayCycle() == PayCycle.MONTHLY) {
            payDayOfMonth = isEndDayOfMonth ? lastDay : contract.getPayDayOfMonth();
        } else payDayOfMonth = null;

        result.setId(contract.getId());
        result.setWorkingPlace(contract.getWorkingPlace());
        result.setNote(contract.getNote());
        result.setPayCycle(contract.getPayCycle());
        result.setPayType(contract.getPayType());
        result.setPayDayOfWeek(contract.getPayDayOfWeek());
        result.setPayDayOfMonth(payDayOfMonth);

        return result;
    }

    public static CalculateWageCommand convertToCommand(WorkingContract contract) {
        return new CalculateWageCommand(
                contract.getPayType(),
                contract.getBaseWage(),
                contract.isPaidBreak(),
                contract.getWeekendRate(),
                contract.getHolidayRate(),
                contract.getNightShiftRate(),
                contract.getOvertimeRate(),
                new TaxSummary(
                        contract.getTaxPolicy().isNationalPension(),
                        contract.getTaxPolicy().isHealthInsurance(),
                        contract.getTaxPolicy().isEmploymentInsurance(),
                        contract.getTaxPolicy().isHasIncomeTax(),
                        contract.getTaxPolicy().isHasLocalIncomeTax(),
                        contract.getTaxPolicy().getManualEntry()
                )
        );
    }
}
