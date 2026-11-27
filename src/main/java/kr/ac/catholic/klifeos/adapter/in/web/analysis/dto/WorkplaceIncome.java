package kr.ac.catholic.klifeos.adapter.in.web.analysis.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkplaceIncome {
    private Long workplaceId;
    private String workplaceName;
    private BigDecimal income;
    private long workMinutes;
}
