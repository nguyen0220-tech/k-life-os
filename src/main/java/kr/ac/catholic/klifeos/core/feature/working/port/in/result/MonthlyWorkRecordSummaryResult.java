package kr.ac.catholic.klifeos.core.feature.working.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MonthlyWorkRecordSummaryResult {
    private List<WorkRecordResult> records;
    private BigDecimal grossSalary;
    private long totalWorkTimeMinutes;
}
