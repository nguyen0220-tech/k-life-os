package kr.ac.catholic.klifeos.core.feature.working.port.in.command;

import java.math.BigDecimal;

public record TaxSummary(
        boolean nationalPension,
        boolean healthInsurance,
        boolean employmentInsurance,
        boolean hasIncomeTax,
        boolean hasLocalIncomeTax,
        BigDecimal manualEntry
) {
}
