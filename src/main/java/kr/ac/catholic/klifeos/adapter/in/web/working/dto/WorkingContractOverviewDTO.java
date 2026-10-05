package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkingContractOverviewDTO {
    private Long id;
    private String workingPlace;
    private String note;
    private PayCycle payCycle;
    private PayDayTarget target;

    private LocalDate thisMonthWorkLastDate;
    private BigDecimal netSalary;
}
