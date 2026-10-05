package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
public class WorkingContractDTO {
    private Long id;
    private Long userId;
    private String workingPlace;
    private String note;
    private PayCycle payCycle;
    private BigDecimal baseWage;
    private boolean paidBreak;
    private boolean nationalPension;
    private boolean healthInsurance;
    private boolean employmentInsurance;
    private boolean accidentInsurance;
    private boolean hasIncomeTax;
    private boolean hasLocalIncomeTax;
    private BigDecimal manualEntry;
    private String manualEntryDesc;
    private LocalDateTime createdAt;
    private WorkingTargetDTO target;
}
