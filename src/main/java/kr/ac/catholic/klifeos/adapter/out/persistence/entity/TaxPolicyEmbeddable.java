package kr.ac.catholic.klifeos.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    private boolean hasIncomeTax; //3%

    @Column(nullable = false)
    private boolean hasLocalIncomeTax; //0.3%

    private Double manualEntry;
    private String manualEntryDesc;
}
