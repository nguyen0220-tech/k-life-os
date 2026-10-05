package kr.ac.catholic.klifeos.adapter.out.persistence.working.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper.UserJpaMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.working.data.TaxPolicyEmbeddable;
import kr.ac.catholic.klifeos.adapter.out.persistence.working.data.WorkRecordJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.working.data.WorkingContractJpaEntity;
import kr.ac.catholic.klifeos.core.domain.TaxPolicy;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;

import java.util.HashSet;

@SuppressWarnings("DuplicatedCode")
public class WorkingJpaMapper {
    public static WorkingContractJpaEntity toEntity(WorkingContract domain) {
        WorkingContractJpaEntity entity = new WorkingContractJpaEntity();
        entity.setId(domain.getId());
        entity.setUser(UserJpaMapper.toEntity(domain.getUser()));
        entity.setWorkingPlace(domain.getWorkingPlace());
        entity.setNote(domain.getNote());
        entity.setPayType(domain.getPayType());
        entity.setPayCycle(domain.getPayCycle());
        entity.setEndOfMonthPay(domain.isEndOfMonthPay());
        entity.setPayDayOfMonth(domain.getPayDayOfMonth());
        entity.setPayDayOfWeek(domain.getPayDayOfWeek());
        entity.setBaseWage(domain.getBaseWage());
        entity.setWeekendRate(domain.getWeekendRate());
        entity.setHolidayRate(domain.getHolidayRate());
        entity.setNightShiftRate(domain.getNightShiftRate());
        entity.setOvertimeRate(domain.getOvertimeRate());
        entity.setPaidBreak(domain.isPaidBreak());
        entity.setEligibleForWeeklyHolidayAllowance(domain.isEligibleForWeeklyHolidayAllowance());
        entity.setContractualWorkingDays(domain.getContractualWorkingDays());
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

    public static WorkingContract toDomain(WorkingContractJpaEntity entity) {
        WorkingContract domain = toDomainProxy(entity);
        domain.setWorkingPlace(entity.getWorkingPlace());
        domain.setNote(entity.getNote());
        domain.setPayType(entity.getPayType());
        domain.setPayCycle(entity.getPayCycle());
        domain.setEndOfMonthPay(entity.isEndOfMonthPay());
        domain.setPayDayOfMonth(entity.getPayDayOfMonth());
        domain.setPayDayOfWeek(entity.getPayDayOfWeek());
        domain.setBaseWage(entity.getBaseWage());
        domain.setWeekendRate(entity.getWeekendRate());
        domain.setHolidayRate(entity.getHolidayRate());
        domain.setNightShiftRate(entity.getNightShiftRate());
        domain.setOvertimeRate(entity.getOvertimeRate());
        domain.setPaidBreak(entity.isPaidBreak());
        domain.setEligibleForWeeklyHolidayAllowance(entity.isEligibleForWeeklyHolidayAllowance());
        domain.setContractualWorkingDays(entity.getContractualWorkingDays() != null ?
                new HashSet<>(entity.getContractualWorkingDays()) : new HashSet<>());
        domain.setCreatedAt(entity.getCreatedAt());

        TaxPolicyEmbeddable taxPolicy = entity.getTaxPolicy();
        if (taxPolicy != null) {
            domain.setTaxPolicy(toTaxPolicyDomain(taxPolicy));
        }

        return domain;
    }

    public static WorkingContract toDomainNonJuhyuSuDang(WorkingContractJpaEntity entity) {
        WorkingContract domain = toDomainProxy(entity);
        domain.setWorkingPlace(entity.getWorkingPlace());
        domain.setNote(entity.getNote());
        domain.setPayType(entity.getPayType());
        domain.setPayCycle(entity.getPayCycle());
        domain.setEndOfMonthPay(entity.isEndOfMonthPay());
        domain.setPayDayOfMonth(entity.getPayDayOfMonth());
        domain.setPayDayOfWeek(entity.getPayDayOfWeek());
        domain.setBaseWage(entity.getBaseWage());
        domain.setWeekendRate(entity.getWeekendRate());
        domain.setHolidayRate(entity.getHolidayRate());
        domain.setNightShiftRate(entity.getNightShiftRate());
        domain.setOvertimeRate(entity.getOvertimeRate());
        domain.setPaidBreak(entity.isPaidBreak());
        domain.setEligibleForWeeklyHolidayAllowance(entity.isEligibleForWeeklyHolidayAllowance());
        domain.setCreatedAt(entity.getCreatedAt());

        TaxPolicyEmbeddable taxPolicy = entity.getTaxPolicy();
        if (taxPolicy != null) {
            domain.setTaxPolicy(toTaxPolicyDomain(taxPolicy));
        }

        return domain;
    }

    private static TaxPolicy toTaxPolicyDomain(TaxPolicyEmbeddable entity) {
        return new TaxPolicy(
                entity.isNationalPension(),
                entity.isHealthInsurance(),
                entity.isEmploymentInsurance(),
                entity.isAccidentInsurance(),
                entity.isHasIncomeTax(),
                entity.isHasLocalIncomeTax(),
                entity.getManualEntry(),
                entity.getManualEntryDesc()
        );
    }

    public static WorkingContract toDomainProxy(WorkingContractJpaEntity entity) {
        WorkingContract domain = new WorkingContract();
        domain.setId(entity.getId());
        domain.setUser(UserJpaMapper.toDomainProxy(entity.getUser()));

        return domain;
    }

    public static WorkRecordJpaEntity toEntity(WorkRecord domain) {
        WorkRecordJpaEntity entity = new WorkRecordJpaEntity();

        entity.setId(domain.getId());
        WorkingContractJpaEntity contractProxy = new WorkingContractJpaEntity();
        contractProxy.setId(domain.getContract().getId());
        entity.setContract(contractProxy);
        entity.setStartTime(domain.getStartTime());
        entity.setEndTime(domain.getEndTime());
        entity.setWorkingDay(domain.getWorkingDay());
        entity.setBreakStartTime(domain.getBreakStartTime());
        entity.setBreakEndTime(domain.getBreakEndTime());
        entity.setOvertimeMinutes(domain.getOvertimeMinutes());
        entity.setNote(domain.getNote());

        return entity;
    }

    public static WorkRecord toDomain(WorkRecordJpaEntity entity) {
        WorkRecord domain = new WorkRecord();

        domain.setId(entity.getId());
        domain.setContract(WorkingJpaMapper.toDomainProxy(entity.getContract()));
        domain.setStartTime(entity.getStartTime());
        domain.setEndTime(entity.getEndTime());
        domain.setWorkingDay(entity.getWorkingDay());
        domain.setBreakStartTime(entity.getBreakStartTime());
        domain.setBreakEndTime(entity.getBreakEndTime());
        domain.setOvertimeMinutes(entity.getOvertimeMinutes());
        domain.setNote(entity.getNote());

        return domain;
    }

    public static WorkRecord toDomainNonUser(WorkRecordJpaEntity entity) {
        WorkRecord domain = new WorkRecord();

        domain.setId(entity.getId());
        WorkingContract contractProxy = new WorkingContract();
        contractProxy.setId(entity.getContract().getId());
        domain.setContract(contractProxy);
        domain.setStartTime(entity.getStartTime());
        domain.setEndTime(entity.getEndTime());
        domain.setWorkingDay(entity.getWorkingDay());
        domain.setBreakStartTime(entity.getBreakStartTime());
        domain.setBreakEndTime(entity.getBreakEndTime());
        domain.setOvertimeMinutes(entity.getOvertimeMinutes());
        domain.setNote(entity.getNote());

        return domain;
    }
}
