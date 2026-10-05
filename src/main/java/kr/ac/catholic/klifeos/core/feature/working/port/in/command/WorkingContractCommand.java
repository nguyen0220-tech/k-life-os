package kr.ac.catholic.klifeos.core.feature.working.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.PayCycle;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public abstract class WorkingContractCommand {
    private String workingPlace;
    private String note;
    private BigDecimal baseWage;
    private PayCycle payCycle;

    private boolean nationalPension;
    private boolean healthInsurance;
    private boolean employmentInsurance;
    private boolean accidentInsurance;

    private boolean hasIncomeTax;
    private boolean hasLocalIncomeTax;
    private BigDecimal manualEntry;
    private String manualEntryDesc;
}
