package kr.ac.catholic.klifeos.core.feature.analysis.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.IncomeAnalyticsResult;

import java.time.YearMonth;

public interface AnalyseIncomeByUserIdUseCase {
    IncomeAnalyticsResult execute(Long userId, YearMonth from, YearMonth to);
}
