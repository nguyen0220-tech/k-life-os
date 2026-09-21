package kr.ac.catholic.klifeos.infrastructure.config.usecase;

import kr.ac.catholic.klifeos.core.usecase.working.CalculateAllowedWorkingHoursUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.CalculateAllowedWorkingHoursUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.usecase.working.strategy.workingtimes.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
            WorkRecordPort workRecordPort) {
        return new CalculateAllowedWorkingHoursUseCaseImpl(handlers, workRecordPort);
    }
}
