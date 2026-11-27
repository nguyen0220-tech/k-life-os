package kr.ac.catholic.klifeos.adapter.in.web.analysis.dto;

import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.WorkplaceIncomeResult;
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
public class MonthlyIncome {
    private YearMonth yearMonth;
    private BigDecimal totalIncome;
    private long totalWorkMinutes;
    private boolean isEstimated;
    private List<WorkplaceIncome> workplaces;
    private BigDecimal changeRate;
}
