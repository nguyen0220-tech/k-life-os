package kr.ac.catholic.klifeos.core.feature.working.port.in.result;

import java.math.BigDecimal;

public record TaxRates(
        BigDecimal nationalPension,
        BigDecimal healthInsurance,
        BigDecimal longTermCare,
        BigDecimal employmentInsurance,
        BigDecimal mockIncomeTax,
        BigDecimal localIncomeTax) {
}