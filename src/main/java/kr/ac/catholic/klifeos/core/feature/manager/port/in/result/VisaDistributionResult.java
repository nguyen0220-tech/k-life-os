package kr.ac.catholic.klifeos.core.feature.manager.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VisaDistributionResult {
    private String visa;
    private long count;
    private BigDecimal rate;

    public VisaDistributionResult(String visa, long count) {
        this.visa = visa;
        this.count = count;
    }
}
