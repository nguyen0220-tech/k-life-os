package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class IncomeAnalyticsResult {
    private String currency;
    private List<MonthlyIncomeResult> months;
    private IncomeSummaryResult summary;
}