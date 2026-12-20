package kr.ac.catholic.klifeos.adapter.out.persistence.working;

import kr.ac.catholic.klifeos.adapter.out.persistence.working.data.SDataWorkRecordRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.working.data.SDataWorkingContractRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.working.mapper.WorkingJpaMapper;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class WorkingPersistenceAdapter
        implements WorkingContractPort, WorkRecordPort {
    private static final int FIRST_DAY = 1;
    private final SDataWorkingContractRepository workingContractRepository;
    private final SDataWorkRecordRepository workRecordRepository;

    @Override
    public Optional<WorkingContract> getWorkingContract(Long id) {
        return workingContractRepository.findWorkingContractWithJuHyuSuDangContractual(id)
                .map(WorkingJpaMapper::toDomain);
    }

    @Override
    public Optional<WorkingContract> getWorkingContractWithJuHyuSuDangContractual(Long id) {
        return workingContractRepository.findWorkingContractWithJuHyuSuDangContractual(id)
                .map(WorkingJpaMapper::toDomain);
    }


    @Override
    public Optional<WorkRecord> getWorkRecordById(Long id) {
        return workRecordRepository.findRecordWithContractById(id)
                .map(WorkingJpaMapper::toDomain);
    }

    @Override
    public void deleteWorkRecordById(Long id) {
        workRecordRepository.deleteWorkRecordByIdDirectly(id);
    }

    @Cacheable(value = "workingContracts", key = "#userId", cacheManager = "redisCacheManager")
    @Override
    public List<WorkingContract> getAllByUserId(Long userId) {
        return workingContractRepository.findAllByUserId(userId).stream()
                .map(WorkingJpaMapper::toDomain)
                .collect(Collectors.toList());
    }

    @CacheEvict(cacheNames = "workingContracts", key = "#workingContract.user.id", cacheManager = "redisCacheManager")
    @Override
    public void save(WorkingContract workingContract) {
        workingContractRepository.save(WorkingJpaMapper.toEntity(workingContract));
    }

    @Override
    public void deleteWorkingContractById(Long id) {
        workingContractRepository.deleteWorkingContractByIdDirectly(id);
    }

    @Override
    public boolean existingTodayRecord(Long contractId, LocalDate workingDay) {
        return workRecordRepository.existsByContractIdAndWorkingDay(contractId, workingDay);
    }

    @Override
    public void save(WorkRecord newWorkRecord) {
        workRecordRepository.save(WorkingJpaMapper.toEntity(newWorkRecord));
    }

    @Override
    public List<WorkRecord> getWorkRecordsByContractIdAndDateRange(
            Long contractId,
            LocalDate rangeStartDate,
            LocalDate rangeEndDate) {

        return workRecordRepository.findAllByContractIdAndDateRange(contractId, rangeStartDate, rangeEndDate).stream()
                .map(WorkingJpaMapper::toDomainNonUser)
                .toList();
    }

    @Override
    public List<WorkRecord> getThisMonthWorkRecordsByContractIds(List<Long> contractIds, YearMonth yearMonth) {
        LocalDate firstDay = yearMonth.atDay(FIRST_DAY);
        LocalDate lastDay = yearMonth.atEndOfMonth();

        return workRecordRepository.findAllByContractIdsAndDateRange(contractIds, firstDay, lastDay).stream()
                .map(WorkingJpaMapper::toDomainNonUser)
                .toList();
    }

    @Override
    public List<WorkRecord> getWeekWorkRecordsWithContract(Long userId, LocalDate startOfWeek, LocalDate endOfWeek) {

        return workRecordRepository.findRecordsWithContractByRange(userId, startOfWeek, endOfWeek).stream()
                .map(WorkingJpaMapper::toDomainOnlyWorkPlace)
                .toList();
    }

    @Override
    public List<WorkRecord> getWorkRecordsByContractIdsAndDateRange(
            List<Long> contractIds,
            LocalDate rangeStartDate,
            LocalDate rangeEndDate) {
        return workRecordRepository
                .findAllByContractIdsAndDateRange(contractIds, rangeStartDate, rangeEndDate).stream()
                .map(WorkingJpaMapper::toDomainNonUser)
                .toList();
    }
}
