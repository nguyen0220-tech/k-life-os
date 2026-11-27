package kr.ac.catholic.klifeos.adapter.in.web.analysis;

import kr.ac.catholic.klifeos.adapter.in.web.analysis.dto.IncomeAnalytics;
import kr.ac.catholic.klifeos.adapter.in.web.analysis.mapper.AnalyticsMapper;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.usecase.AnalyseIncomeByUserIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

import java.time.YearMonth;

@Controller
@RequiredArgsConstructor
public class AnalysisResolver {
    private final AnalyseIncomeByUserIdUseCase analyseIncomeByUserIdUseCase;

    @QueryMapping
    public IncomeAnalytics incomeAnalytics(
            @AuthenticationPrincipal Long userId,
            @Argument YearMonth from,
            @Argument YearMonth to
    ) {
        return AnalyticsMapper.toIncomeAnalytics(
                analyseIncomeByUserIdUseCase.execute(userId, from, to));
    }
}
