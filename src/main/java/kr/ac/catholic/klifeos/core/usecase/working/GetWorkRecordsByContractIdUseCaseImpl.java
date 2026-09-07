package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.CalculateDailyWageCommand;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.mapperdomain.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;
import kr.ac.catholic.klifeos.core.usecase.manager.port.out.HolidayPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkRecordsByContractIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Set;

@UseCase
@RequiredArgsConstructor
public class GetWorkRecordsByContractIdUseCaseImpl implements GetWorkRecordsByContractIdUseCase {
    private final WorkRecordPort workRecordPort;
    private final HolidayPort holidayPort;

    @Override
    public List<WorkRecordResult> execute(Long contractId, YearMonth yearMonth, CalculateDailyWageCommand command) {
        List<WorkRecord> records = workRecordPort.getThisMonthWorkRecords(contractId, yearMonth);
        if (records.isEmpty()) {
            return List.of();
        }

        Set<LocalDate> dates = getHolidaySet(yearMonth);

        List<WorkRecord> finalRecords = records.stream()
                .peek(r -> {
                    r.setWorkTimeDetails();
                    boolean isHoliday = dates.contains(r.getWorkingDay());
                    r.setDailyWage(command, isHoliday);
                })
                .toList();
        return finalRecords.stream()
                .map(WorkingDomainMapper::toWorkRecordResult)
                .toList();
    }

    private Set<LocalDate> getHolidaySet(YearMonth yearMonth) {
        int year = yearMonth.getYear();
        LocalDate firstYear = LocalDate.of(year, 1, 1);
        LocalDate lastYear = LocalDate.of(year, 12, 31);

        return holidayPort.getHolidaysFromDB(firstYear, lastYear);
    }
}
