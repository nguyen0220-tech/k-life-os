package kr.ac.catholic.klifeos.adapter.out.external.evn;

import kr.ac.catholic.klifeos.core.feature.working.port.in.result.TaxRates;
import kr.ac.catholic.klifeos.core.feature.working.port.out.TaxRatePort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TaxRateAdapter implements TaxRatePort {
    private final BigDecimal nationalPension;
    private final BigDecimal healthInsurance;
    private final BigDecimal longTermCare;
    private final BigDecimal employmentInsurance;
    private final BigDecimal mockIncomeTax;
    private final BigDecimal localIncomeTax;

    public TaxRateAdapter(
            @Value("${national-pension}") BigDecimal nationalPension,
            @Value("${health-insurance}") BigDecimal healthInsurance,
            @Value("${long-term-care}") BigDecimal longTermCare,
            @Value("${employment-insurance}") BigDecimal employmentInsurance,
            @Value("${mock-income-tax-}") BigDecimal mockIncomeTax,
            @Value("${local-income-tax}") BigDecimal localIncomeTax) {
        this.nationalPension = nationalPension;
        this.healthInsurance = healthInsurance;
        this.longTermCare = longTermCare;
        this.employmentInsurance = employmentInsurance;
        this.mockIncomeTax = mockIncomeTax;
        this.localIncomeTax = localIncomeTax;
    }

    @Override
    public TaxRates getTaxRates() {
        return new TaxRates(
                nationalPension,
                healthInsurance,
                longTermCare,
                employmentInsurance,
                mockIncomeTax,
                localIncomeTax
        );
    }
}
