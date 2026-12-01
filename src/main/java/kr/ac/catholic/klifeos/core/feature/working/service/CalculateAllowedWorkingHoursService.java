package kr.ac.catholic.klifeos.core.feature.working.service;

import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import kr.ac.catholic.klifeos.core.exception.UnsupportedStrategyException;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.WorkTimeStatus;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WeeklyWokHoursResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.CalculateAllowedWorkingHoursUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.feature.working.service.strategy.CalculateAllowedWorkingTimeHandler;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculateAllowedWorkingHoursService implements CalculateAllowedWorkingHoursUseCase {
    private final Map<ProgramType, CalculateAllowedWorkingTimeHandler> handlerMap;
    private final WorkRecordPort workRecordPort;
    private final Clock clock;

    private static final Map<Visa, ProgramType> programTypeMap = Map.of(
            Visa.D_4_1, ProgramType.LANGUAGE,
            Visa.D_2_1, ProgramType.ASSOCIATE,
            Visa.D_2_2, ProgramType.BACHELOR,
            Visa.D_2_3, ProgramType.MASTER,
            Visa.D_2_4, ProgramType.MASTER
    );

    public CalculateAllowedWorkingHoursService(
            List<CalculateAllowedWorkingTimeHandler> handlers,
            WorkRecordPort workRecordPort,
            Clock clock) {
        this.handlerMap = handlers.stream()
                .collect(Collectors.toMap(
                        CalculateAllowedWorkingTimeHandler::getProgramType,
                        handler -> handler
                ));
        this.workRecordPort = workRecordPort;
        this.clock = clock;
    }

    @Override
    public WeeklyWokHoursResult execute(CalculateWorkingHoursCommand command) {
        LocalDate today = LocalDate.now(clock);

        ProgramType type = command.getVisa() == null
                ? ProgramType.UNKNOWN
                : programTypeMap.getOrDefault(command.getVisa(), ProgramType.UNKNOWN);

        CalculateAllowedWorkingTimeHandler handler = handlerMap.get(type);
        if (handler == null) {
            throw new UnsupportedStrategyException("지원하지 않는 프로그램입니다");
        }

        Long allowedMinutes = handler.calculateAllowedTimes(command);

        List<WorkRecord> records = getWeeklyWorkRecords(command.getUserId(), today);
        long workMinutes = calculateWorkHours(records, today);

        String timeStatus = buildWorkTimeStatus(workMinutes, allowedMinutes);

        return new WeeklyWokHoursResult(
                allowedMinutes,
                workMinutes,
                timeStatus
        );
    }

    private List<WorkRecord> getWeeklyWorkRecords(Long userId, LocalDate today) {
        LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);
        LocalDate endOfWeek = today.with(DayOfWeek.SUNDAY);

        return workRecordPort.getWeeklyWorkRecordsWithContract(userId, startOfWeek, endOfWeek);
    }

    // 법무부법에 따라 주말 근무시간이 제외됨
    private long calculateWorkHours(List<WorkRecord> records, LocalDate today) {
        long totalMinutes = 0;

        for (WorkRecord record : records) {
            LocalDate workingDay = record.getWorkingDay();
            DayOfWeek day = workingDay.getDayOfWeek();

            // Bỏ qua thứ 7, Chủ nhật và các ngày ở tương lai (sau ngày hôm nay)
            if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY || workingDay.isAfter(today)) {
                continue;
            }

            record.setWorkTimeDetails();
            totalMinutes += record.getTotalMinutes() + record.getOvertimeMinutes();
        }

        return totalMinutes;
    }

    private String buildWorkTimeStatus(long workMinutes, Long allowedMinutes) {
        if (allowedMinutes == null) {
            return WorkTimeStatus.NOT_AVAILABLE.getMessage();
        }
        if (workMinutes < allowedMinutes) {
            return WorkTimeStatus.NORMAL.getMessage();
        } else if (workMinutes == allowedMinutes) {
            return WorkTimeStatus.LIMIT_REACHED.getMessage();
        } else {
            return WorkTimeStatus.LIMIT_EXCEEDED.getMessage();
        }
    }
}