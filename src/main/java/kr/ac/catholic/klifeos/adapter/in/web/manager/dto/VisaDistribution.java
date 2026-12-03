package kr.ac.catholic.klifeos.adapter.in.web.manager.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VisaDistribution {
    private String visa;
    private long count;
    private BigDecimal rate;
}
