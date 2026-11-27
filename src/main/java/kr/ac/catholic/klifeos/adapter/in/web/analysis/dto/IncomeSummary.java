package kr.ac.catholic.klifeos.adapter.in.web.analysis.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.YearMonth;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class IncomeSummary {
    private BigDecimal totalIncome;
    private BigDecimal averageMonthlyIncome;
    private YearMonth bestMonth;
}
