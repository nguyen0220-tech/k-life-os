package kr.ac.catholic.klifeos.infrastructure.config.usecase;

import kr.ac.catholic.klifeos.core.feature.analysis.port.in.usecase.AnalyseWeekScheduleUseCase;
import kr.ac.catholic.klifeos.core.feature.analysis.service.AnalyseWeekScheduleService;
import kr.ac.catholic.klifeos.core.feature.analysis.service.alert.AlertFactory;
import kr.ac.catholic.klifeos.core.feature.analysis.service.schedule.ScheduleConflictAnalyzer;
import kr.ac.catholic.klifeos.core.feature.analysis.service.schedule.ScheduleDayFactory;
import kr.ac.catholic.klifeos.core.feature.analysis.service.wokrtime.*;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CourseTimePort;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.util.List;

@Configuration
public class AnalyseWeekScheduleUseCaseConfig {

    @Bean
    public CalculateAllowedWorkingTimeHandler associateProgramVisaStrategy() {
        return new AssociateProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingTimeHandler bachelorProgramVisaStrategy() {
        return new BachelorProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingTimeHandler languageProgramVisaStrategy() {
        return new LanguageProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingTimeHandler masterProgramVisaStrategy() {
        return new MasterProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingTimeHandler unknownProgramVisaStrategy() {
        return new UnknownProgramStrategy();
    }

    @Bean
    public AlertFactory alertFactory() {
        return new AlertFactory();
    }

    @Bean
    public ScheduleConflictAnalyzer scheduleConflictAnalyzer(AlertFactory aFactory) {
        return new ScheduleConflictAnalyzer(aFactory);
    }

    @Bean
    public ScheduleDayFactory scheduleDayFactory(ScheduleConflictAnalyzer conflictAnalyzer) {
        return new ScheduleDayFactory(conflictAnalyzer);
    }

    @Bean
    public AnalyseWeekScheduleUseCase calculateAllowedWorkingHoursUseCase(
            List<CalculateAllowedWorkingTimeHandler> handlers,
            WorkRecordPort workRecordPort,
            CourseTimePort courseTimePort,
            Clock clock,
            ScheduleDayFactory scheduleDayFactory,
            AlertFactory alertFactory) {
        return new AnalyseWeekScheduleService(
                handlers, workRecordPort, courseTimePort, clock, scheduleDayFactory, alertFactory
        );
    }
}
