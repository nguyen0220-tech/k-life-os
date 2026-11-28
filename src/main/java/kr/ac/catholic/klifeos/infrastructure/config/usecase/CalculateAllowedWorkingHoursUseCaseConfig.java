package kr.ac.catholic.klifeos.infrastructure.config.usecase;

import kr.ac.catholic.klifeos.core.feature.working.service.CalculateAllowedWorkingHoursService;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.CalculateAllowedWorkingHoursUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.feature.working.service.strategy.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.util.List;

@Configuration
public class CalculateAllowedWorkingHoursUseCaseConfig {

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
    public CalculateAllowedWorkingHoursUseCase calculateAllowedWorkingHoursUseCase(
            List<CalculateAllowedWorkingTimeHandler> handlers,
            WorkRecordPort workRecordPort,
            Clock clock) {
        return new CalculateAllowedWorkingHoursService(handlers, workRecordPort, clock);
    }
}
