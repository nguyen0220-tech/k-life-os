package kr.ac.catholic.klifeos.adapter.in.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class WorkRecordListDTO {
    private List<WorkRecordDTO> data;
    private BigDecimal grossSalary;
    private BigDecimal netSalary;
    private long totalWorkTimeMinutes;
}
