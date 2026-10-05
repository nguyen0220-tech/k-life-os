package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import java.math.BigDecimal;
import java.util.List;

public record WorkSummaryDTO(
        Long id,
        String workingPlace,
        BigDecimal grossSalary,
        long totalWorkTimeMinutes,
        List<WorkRecordDTO> workRecords
) {
}
