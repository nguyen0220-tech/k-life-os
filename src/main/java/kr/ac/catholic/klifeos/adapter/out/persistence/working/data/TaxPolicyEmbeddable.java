package kr.ac.catholic.klifeos.adapter.out.persistence.working.data;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaxPolicyEmbeddable {
    @Column(nullable = false)
    private boolean nationalPension;

    @Column(nullable = false)
    private boolean healthInsurance;

    @Column(nullable = false)
    private boolean employmentInsurance;

    @Column(nullable = false)
    private boolean accidentInsurance;

    @Column(nullable = false)
    private boolean hasIncomeTax;

    @Column(nullable = false)
    private boolean hasLocalIncomeTax;

    private BigDecimal manualEntry;
    private String manualEntryDesc;
}
