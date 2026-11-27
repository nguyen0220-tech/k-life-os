package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkplaceIncomeResult {
    private Long workplaceId;
    private String workplaceName;
    private BigDecimal income;
    private long workMinutes;
}
