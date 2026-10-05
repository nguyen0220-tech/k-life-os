package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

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
public class WorkingOverview {
    private List<WorkingContractOverviewDTO> data;
    private int jobs;
    private YearMonth thisMonth;
}
