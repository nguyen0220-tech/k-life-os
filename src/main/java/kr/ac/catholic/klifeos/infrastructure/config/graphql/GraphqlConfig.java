package kr.ac.catholic.klifeos.infrastructure.config.graphql;

import graphql.scalars.ExtendedScalars;
import kr.ac.catholic.klifeos.adapter.in.dto.DailyWorkingDTO;
import kr.ac.catholic.klifeos.adapter.in.dto.MonthlyWorkingDTO;
import kr.ac.catholic.klifeos.adapter.in.dto.WeeklyWorkingDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

@Configuration
public class GraphqlConfig {

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer() {
        return wiringBuilder -> wiringBuilder
                .scalar(ExtendedScalars.GraphQLBigDecimal)
                .scalar(ExtendedScalars.GraphQLLong)
                .scalar(ExtendedScalars.Date)
                .scalar(ExtendedScalars.LocalTime)
                .type("WorkingTarget", typeWiring -> typeWiring
                        .typeResolver(env -> {
                            Object src = env.getObject();
                            if (src instanceof DailyWorkingDTO) {
                                return env.getSchema().getObjectType("DailyWorking");
                            }
                            if (src instanceof WeeklyWorkingDTO) {
                                return env.getSchema().getObjectType("WeeklyWorking");
                            }
                            if (src instanceof MonthlyWorkingDTO) {
                                return env.getSchema().getObjectType("MonthlyWorking");
                            }
                            return null;
                        }));
    }
}
