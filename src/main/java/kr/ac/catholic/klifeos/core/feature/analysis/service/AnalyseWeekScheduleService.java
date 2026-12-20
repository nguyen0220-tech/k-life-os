package kr.ac.catholic.klifeos.core.feature.analysis.service;

import kr.ac.catholic.klifeos.core.domain.CourseTime;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import kr.ac.catholic.klifeos.core.exception.UnsupportedStrategyException;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.*;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.usecase.AnalyseWeekScheduleUseCase;
import kr.ac.catholic.klifeos.core.feature.analysis.service.alert.AlertFactory;
import kr.ac.catholic.klifeos.core.feature.analysis.service.schedule.ScheduleDayFactory;
import kr.ac.catholic.klifeos.core.feature.analysis.service.wokrtime.CalculateAllowedWorkingTimeHandler;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CourseTimePort;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AnalyseWeekScheduleService implements AnalyseWeekScheduleUseCase {
    private final Map<ProgramType, CalculateAllowedWorkingTimeHandler> handlerMap;
    private final WorkRecordPort workRecordPort;
    private final CourseTimePort courseTimePort;
    private final Clock clock;
    private final ScheduleDayFactory scheduleDayFactory;
    private final AlertFactory alertFactory;

    private static final Map<Visa, ProgramType> programTypeMap = Map.of(
            Visa.D_4_1, ProgramType.LANGUAGE,
            Visa.D_2_1, ProgramType.ASSOCIATE,
            Visa.D_2_2, ProgramType.BACHELOR,
            Visa.D_2_3, ProgramType.MASTER,
            Visa.D_2_4, ProgramType.MASTER
    );

    public AnalyseWeekScheduleService(
            List<CalculateAllowedWorkingTimeHandler> handlers,
            WorkRecordPort workRecordPort,
            CourseTimePort courseTimePort,
            Clock clock,
            ScheduleDayFactory scheduleDayFactory,
            AlertFactory alertFactory) {
        this.handlerMap = handlers.stream()
                .collect(Collectors.toMap(
                        CalculateAllowedWorkingTimeHandler::getProgramType,
                        handler -> handler
                ));
        this.workRecordPort = workRecordPort;
        this.courseTimePort = courseTimePort;
        this.clock = clock;
        this.scheduleDayFactory = scheduleDayFactory;
        this.alertFactory = alertFactory;
    }

    @Override
    public WeekSchedule execute(CalculateWorkingHoursCommand command) {
        LocalDate today = LocalDate.now(clock);
        LocalDate weekStart = today.with(DayOfWeek.MONDAY);
        LocalDate weekEnd = today.with(DayOfWeek.SUNDAY);

        ProgramType type = command.getVisa() == null
                ? ProgramType.UNKNOWN
                : programTypeMap.getOrDefault(command.getVisa(), ProgramType.UNKNOWN);

        CalculateAllowedWorkingTimeHandler handler = handlerMap.get(type);
        if (handler == null) {
            throw new UnsupportedStrategyException("지원하지 않는 프로그램입니다");
        }

        Long allowedMinutes = handler.calculateAllowedTimes(command);

        Long userId = command.getUserId();
        List<WorkRecord> records = getWeekWorkRecords(userId, weekStart, weekEnd);
        records.forEach(WorkRecord::setWorkTimeDetails);

        WeekWorkSummaryResult workSummary = buildWorkSummary(allowedMinutes, records, today);

        List<CourseTime> courseTimes = getWeekCourseTime(userId, weekStart, weekEnd);

        ScheduleAnalysisResult analysisResult = scheduleDayFactory.create(
                weekStart, records, courseTimes, today
        );

        List<ScheduleDay> days = analysisResult.days();

        List<AlertResult> alerts = new ArrayList<>(analysisResult.alerts());

        //visa,topik alerts
        alertFactory.addAlerts(
                alerts,
                command.getVisaRemainingDays(),
                command.getTopikRemainingDays(),
                workSummary
        );

        return new WeekSchedule(
                today, weekStart, weekEnd, workSummary, days, alerts
        );
    }

    private WeekWorkSummaryResult buildWorkSummary(
            Long allowedMinutes,
            List<WorkRecord> records,
            LocalDate today) {
        WeekWorkMinutesDetails minutesDetails = calculateWorkHours(records, today);

        return new WeekWorkSummaryResult(
                allowedMinutes,
                minutesDetails.completedWorkMinutes(),
                minutesDetails.plannedWorkMinutes()
        );
    }

    private List<WorkRecord> getWeekWorkRecords(Long userId, LocalDate startOfWeek, LocalDate endOfWeek) {
        return workRecordPort.getWeekWorkRecordsWithContract(userId, startOfWeek, endOfWeek);
    }

    private List<CourseTime> getWeekCourseTime(Long userId, LocalDate startOfWeek, LocalDate endOfWeek) {
        return courseTimePort.getCourseTimesWithCourseByUserIdAndRange(userId, startOfWeek, endOfWeek);
    }

    // 법무부법에 따라 주말 근무시간이 제외됨
    private WeekWorkMinutesDetails calculateWorkHours(List<WorkRecord> records, LocalDate today) {
        long completedMinutes = 0;
        long planedMinutes = 0;

        for (WorkRecord record : records) {

            LocalDate workingDate = record.getWorkingDay();
            DayOfWeek day = workingDate.getDayOfWeek();

            //    Bỏ qua thứ 7, Chủ nhật
            if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
                continue;
            }
            long dailyWorkMinutes = record.getTotalMinutes() + record.getOvertimeMinutes();

            if (!workingDate.isAfter(today)) {
                completedMinutes += dailyWorkMinutes;
            } else
                planedMinutes += dailyWorkMinutes;
        }

        return new WeekWorkMinutesDetails(completedMinutes, planedMinutes);
    }
}