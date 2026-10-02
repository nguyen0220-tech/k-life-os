package kr.ac.catholic.klifeos.core.result;

import java.math.BigDecimal;
import java.util.List;

public record WorkingContractSummaryResult(
        Long id,
        String workingPlace,
        BigDecimal grossSalary,
        long totalWorkTimeMinutes,
        List<WorkRecordResult> recordResults
) {
}
