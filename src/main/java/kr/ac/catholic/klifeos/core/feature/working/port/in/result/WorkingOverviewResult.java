package kr.ac.catholic.klifeos.core.feature.working.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.YearMonth;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkingOverviewResult {
    private List<WorkingContractOverviewResult> workingContractResults;
    private int totalJobs;
    private YearMonth thisMonth;
}
