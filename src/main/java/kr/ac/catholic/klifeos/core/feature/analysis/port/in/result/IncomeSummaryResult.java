package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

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
public class IncomeSummaryResult {
    private BigDecimal totalIncome;
    private BigDecimal averageMonthlyIncome;
    private YearMonth bestMonth;
}
