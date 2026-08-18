package kr.ac.catholic.klifeos.adapter.out.persistence.mapperjpa;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.TaxPolicyEmbeddable;
import kr.ac.catholic.klifeos.adapter.out.persistence.entity.WorkingContractJpaEntity;
import kr.ac.catholic.klifeos.core.domain.TaxPolicy;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;

public class WorkingJpaMapper {
    public static WorkingContractJpaEntity toWorkingContractJpaEntity(WorkingContract domain) {
        WorkingContractJpaEntity entity = new WorkingContractJpaEntity();
        entity.setId(domain.getId());
        entity.setUser(UserJpaMapper.toEntity(domain.getUser()));
        entity.setWorkingPlace(domain.getWorkingPlace());
        entity.setNote(domain.getNote());
        entity.setPayType(domain.getPayType());
        entity.setPayCycle(domain.getPayCycle());
        entity.setIsEndOfMonthPay(domain.getIsEndOfMonthPay());
        entity.setPayDayOfMonth(domain.getPayDayOfMonth());
        entity.setPayDayOfWeek(domain.getPayDayOfWeek());
        entity.setBaseWage(domain.getBaseWage());
        entity.setWeekendRate(domain.getWeekendRate());
        entity.setHolidayRate(domain.getHolidayRate());
        entity.setNightShiftRate(domain.getNightShiftRate());
        entity.setOvertimeRate(domain.getOvertimeRate());
        entity.setPaidBreak(domain.isPaidBreak());
        entity.setEligibleForWeeklyHolidayAllowance(domain.isEligibleForWeeklyHolidayAllowance());
        entity.setCreatedAt(domain.getCreatedAt());

        TaxPolicy taxPolicy = domain.getTaxPolicy();

        if (taxPolicy != null) {
            TaxPolicyEmbeddable taxEmbeddable = toTaxPolicyJpaEntity(taxPolicy);
            entity.setTaxPolicy(taxEmbeddable);
        }

        return entity;
    }

    private static TaxPolicyEmbeddable toTaxPolicyJpaEntity(TaxPolicy domain) {
        return new TaxPolicyEmbeddable(
                domain.isNationalPension(),
                domain.isHealthInsurance(),
                domain.isEmploymentInsurance(),
                domain.isAccidentInsurance(),
                domain.isHasIncomeTax(),
                domain.isHasLocalIncomeTax(),
                domain.getManualEntry(),
                domain.getManualEntryDesc()
        );
    }
}
