package kr.ac.catholic.klifeos.core.feature.working.port.in.result;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import kr.ac.catholic.klifeos.core.domain.constant.PayType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

@Getter
@Setter
public class WorkingContractOverviewResult {
    private Long id;
    private String workingPlace;
    private String note;
    private PayCycle payCycle;
    private PayType payType;
    private DayOfWeek payDayOfWeek;
    private Integer payDayOfMonth;

    private LocalDate thisMonthWorkLastDate;
    private BigDecimal netSalary;

}
