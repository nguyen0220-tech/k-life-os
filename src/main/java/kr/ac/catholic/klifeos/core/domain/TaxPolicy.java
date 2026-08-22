package kr.ac.catholic.klifeos.core.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TaxPolicy {
    //4대보험
    private boolean nationalPension;
    private boolean healthInsurance;
    private boolean employmentInsurance;
    private boolean accidentInsurance;

    private boolean hasIncomeTax; //근로소득 간이세액표에 의한 원천징수 / 근로소득세
    private boolean hasLocalIncomeTax; //지방소득세
    private BigDecimal manualEntry;
    private String manualEntryDesc;
}
