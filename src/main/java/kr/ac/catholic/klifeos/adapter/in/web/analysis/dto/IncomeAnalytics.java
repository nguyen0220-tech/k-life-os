package kr.ac.catholic.klifeos.adapter.in.web.analysis.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class IncomeAnalytics {
    private String currency;
    private List<MonthlyIncome> months;
    private IncomeSummary summary;
}
