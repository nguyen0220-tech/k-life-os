package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MonthlyIncomeResult {
    private YearMonth yearMonth;
    private BigDecimal totalIncome;
    private long totalWorkMinutes;
    private boolean isEstimated;
    private List<WorkplaceIncomeResult> workplaces;
    private BigDecimal changeRate;
}