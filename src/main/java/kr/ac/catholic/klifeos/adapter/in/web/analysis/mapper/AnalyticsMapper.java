package kr.ac.catholic.klifeos.adapter.in.web.analysis.mapper;

import kr.ac.catholic.klifeos.adapter.in.web.analysis.dto.IncomeAnalytics;
import kr.ac.catholic.klifeos.adapter.in.web.analysis.dto.IncomeSummary;
import kr.ac.catholic.klifeos.adapter.in.web.analysis.dto.MonthlyIncome;
import kr.ac.catholic.klifeos.adapter.in.web.analysis.dto.WorkplaceIncome;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.IncomeAnalyticsResult;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.IncomeSummaryResult;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.MonthlyIncomeResult;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.WorkplaceIncomeResult;

public class AnalyticsMapper {
    public static IncomeAnalytics toIncomeAnalytics(IncomeAnalyticsResult result) {
        IncomeAnalytics incomeAnalytics = new IncomeAnalytics();
        incomeAnalytics.setCurrency(result.getCurrency());
        incomeAnalytics.setMonths(result.getMonths().stream()
                .map(AnalyticsMapper::toMonthlyIncome)
                .toList());
        incomeAnalytics.setSummary(toIncomeSummary(result.getSummary()));

        return incomeAnalytics;
    }

    private static IncomeSummary toIncomeSummary(IncomeSummaryResult result) {
        return new IncomeSummary(
                result.getTotalIncome(),
                result.getAverageMonthlyIncome(),
                result.getBestMonth()
        );
    }

    private static MonthlyIncome toMonthlyIncome(MonthlyIncomeResult result) {
        return new MonthlyIncome(
                result.getYearMonth(),
                result.getTotalIncome(),
                result.getTotalWorkMinutes(),
                result.isEstimated(),
                result.getWorkplaces().stream()
                        .map(AnalyticsMapper::toWorkplaceIncome)
                        .toList(),
                result.getChangeRate()
        );
    }

    private static WorkplaceIncome toWorkplaceIncome(WorkplaceIncomeResult result) {
        return new WorkplaceIncome(
                result.getWorkplaceId(),
                result.getWorkplaceName(),
                result.getIncome(),
                result.getWorkMinutes()
        );
    }
}
