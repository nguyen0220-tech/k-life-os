package kr.ac.catholic.klifeos.infrastructure.config.usecase;

import kr.ac.catholic.klifeos.core.usecase.working.CalculateAllowedWorkingHoursUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.CalculateAllowedWorkingHoursUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.strategy.workinghours.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class CalculateAllowedWorkingHoursUseCaseConfig {

    @Bean
    public CalculateAllowedWorkingHoursHandler associateProgramVisaStrategy() {
        return new AssociateProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler bachelorProgramVisaStrategy() {
        return new BachelorProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler languageProgramVisaStrategy() {
        return new LanguageProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler masterProgramVisaStrategy() {
        return new MasterProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler unknownProgramVisaStrategy() {
        return new UnknownProgramStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursUseCase calculateAllowedWorkingHoursUseCase(
            List<CalculateAllowedWorkingHoursHandler> handlers) {
        return new CalculateAllowedWorkingHoursUseCaseImpl(handlers);
    }
}
